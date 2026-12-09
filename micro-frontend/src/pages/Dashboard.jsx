import Navbar from "../components/Navbar"

function Dashboard() {

  return (

    <div>

      <Navbar />

      <div className="p-10">

        <h1 className="text-4xl font-bold">
          User Dashboard
        </h1>

        <p className="mt-5">
          Welcome to Microservices Project
        </p>

      </div>

    </div>
  )
}

export default Dashboard