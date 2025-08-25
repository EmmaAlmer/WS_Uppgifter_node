
import express from "express"
import { env } from "process"
import { closeDB, runDB } from "./database.ts"

interface UserInterface{
    id: number
    name: string
    password: string
}

const app = express()
const port: number = Number(env.PORT) || 3000
app.get("/", (request, response) => {
response.send("Hello world!")
})
app.get("/getUser", (request, response) => {

    const getUser: UserInterface = {
        id: 1,
        name: "name",
        password: "password"
    }
    
    return response.status(201).send(getUser)
})

app.listen(port, "0.0.0.0", () => {console.log("listening on port " + port)})

async function startServer() {
try {
 await runDB()
 app.listen(port, () => {
 console.log(`Listening to port ${port}`)
 console.log(`Start the app: http://localhost:${port}`)
 })

 process.on("SIGINT", async () => {
 console.log("Cleaning up...")
 await closeDB()
 process.exit(0)
 })

 } catch (error) {
 console.log(error)
 }
}
startServer()
