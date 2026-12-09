import { Link, useNavigate } from "react-router-dom"
import { useState } from "react";

function Navbar() {

  const navigate = useNavigate()

  const username = localStorage.getItem("username")

  const role = localStorage.getItem("role")

  const handleLogout = () => {

    localStorage.removeItem("token")

    localStorage.removeItem("username")

    localStorage.removeItem("email")

    localStorage.removeItem("role")

    // alert("Logout Success")

    navigate("/")
  }

  const [showProfile, setShowProfile] = useState(false);


  const email = localStorage.getItem("email");


  return (

    <div className="bg-black text-white p-5 flex justify-between items-center">

      {/* <div className="flex gap-5">

        <Link to="/dashboard">
          Dashboard
        </Link>

        <Link to="/products">
          Products
        </Link>

        <Link to="/orders">
          Orders
        </Link>

        {
          role === "ADMIN" && (

            <Link to="/admin">
              Admin Dashboard
            </Link>
          )
        }

      </div> */}
      <div className="flex gap-5">

        {
          role === "ADMIN" ? (

            <Link to="/admin">
              Admin Dashboard
            </Link>

          ) : (

            <>

              <Link to="/dashboard">
                Dashboard
              </Link>

              <Link to="/products">
                Products
              </Link>

              <Link to="/orders">
                Orders
              </Link>

            </>

          )
        }

      </div>

      <div className="relative">
        <button
          onClick={() => setShowProfile(!showProfile)}
          className="hover:text-blue-400 font-semibold"
        >
          Welcome {username} ▼
        </button>

        {showProfile && (
          <div className="absolute right-0 mt-3 w-72 bg-white text-black rounded-xl shadow-2xl p-5 z-50">
            <div className="flex flex-col items-center">
              <div className="w-16 h-16 rounded-full bg-gray-300 flex items-center justify-center text-2xl font-bold">
                {username?.charAt(0).toUpperCase()}
              </div>

              <h2 className="mt-3 text-xl font-bold">
                {username}
              </h2>

              <p className="text-gray-500">
                {email}
              </p>

              <span className="mt-2 bg-blue-100 text-blue-700 px-3 py-1 rounded-full text-sm">
                {role}
              </span>
            </div>

            <hr className="my-4" />

            <button
              onClick={handleLogout}
              className="w-full bg-red-500 text-white py-2 rounded-lg hover:bg-red-600"
            >
              Logout
            </button>
          </div>
        )}
      </div>

    </div>
  )
}

export default Navbar