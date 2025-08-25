import { Db, MongoClient, ServerApiVersion } from "mongodb"
import dotenv from 'dotenv'

dotenv.config()
// Runtime-Validation
const uri: string | undefined = process.env.DB_CONNECTION_STRING
const dbName: string | undefined = process.env.DB_NAME

if( !dbName){
    console.error('MongoDB name is missing.');
  process.exit(1); // Avsluta om variabeln inte finns
}

if (!uri) {
  console.error('MongoDB connection string is missing.');
  process.exit(1); // Avsluta om variabeln inte finns
}
const client = new MongoClient(uri, {
serverApi: {
 version: ServerApiVersion.v1,
 strict: true,
 deprecationErrors: true,
 },
})
let isConnected = false

/** Attempts to connect to database.
* Returns a promise.
* Throws error at failed attempt. */
export async function runDB(): Promise<void> {
if (isConnected) return // prevent duplicate connects
try {
 await client.connect()
 await client.db("admin").command({ ping: 1 })
 isConnected = true
 console.log("Db is up and running")
 } catch (err) {
 console.error(err)
 throw err
 }
}

export function getDB(): Db {
if (!isConnected) {
 throw new Error(" Tried to access DB before connecting")
 }
return client.db(dbName)
}
export async function closeDB(): Promise<void> {
await client.close()
isConnected = false
console.log("Mongodb connection closed")
}

