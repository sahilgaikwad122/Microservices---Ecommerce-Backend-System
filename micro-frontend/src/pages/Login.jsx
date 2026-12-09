// import { useState } from "react"
// import { useNavigate, Link } from "react-router-dom"
// import API from "../services/api"

// function Login() {

//   const navigate = useNavigate()

//   const [email, setEmail] = useState("")

//   const [password, setPassword] = useState("")

//   const handleLogin = async () => {

//     try {

//       const response = await API.post("/auth/login", {

//         email,
//         password
//       })

//       console.log(response.data)

//       localStorage.setItem("token", response.data.token)

//       localStorage.setItem("username", response.data.username)

//       localStorage.setItem("email", response.data.email)

//       localStorage.setItem("role", response.data.role)

//       alert("Login Success")

//       if(response.data.role === "ADMIN") {

//         navigate("/admin")

//       } else {

//         navigate("/dashboard")
//       }

//     } catch(error) {

//       console.log(error)

//       alert("Login Failed")
//     }
//   }

//   return (

//     <div className="min-h-screen bg-gray-100 flex justify-center items-center">

//       <div className="bg-white shadow-2xl rounded-3xl w-[420px] p-10">

//         <div className="text-center mb-8">

//           <h1 className="text-5xl font-bold mb-3">
//             Welcome Back
//           </h1>

//           <p className="text-gray-500">
//             Login to continue shopping
//           </p>

//         </div>

//         <div className="space-y-5">

//           <input
//             type="email"
//             placeholder="Enter email"
//             className="border border-gray-300 w-full p-4 rounded-2xl outline-none focus:ring-2 focus:ring-black"
//             value={email}
//             onChange={(e) => setEmail(e.target.value)}
//           />

//           <input
//             type="password"
//             placeholder="Enter password"
//             className="border border-gray-300 w-full p-4 rounded-2xl outline-none focus:ring-2 focus:ring-black"
//             value={password}
//             onChange={(e) => setPassword(e.target.value)}
//           />

//           <button
//             onClick={handleLogin}
//             className="bg-black hover:bg-gray-800 transition text-white w-full p-4 rounded-2xl text-lg font-semibold"
//           >
//             Login
//           </button>

//         </div>

//         <p className="mt-8 text-center text-gray-600">

//           New User ?

//           <Link
//             to="/register"
//             className="text-black font-bold ml-2 hover:underline"
//           >
//             Register
//           </Link>

//         </p>

//       </div>

//     </div>
//   )
// }

// export default Login



import { useState } from "react";
import { useNavigate, Link } from "react-router-dom";
import API from "../services/api";
import bgImage from "../assets/login-bg-pic.jpg";

function Login() {
  const navigate = useNavigate();

  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");

  const handleLogin = async () => {
    try {
      const response = await API.post("/auth/login", {
        email,
        password,
      });

      console.log(response.data);

      localStorage.setItem("token", response.data.token);
      localStorage.setItem("username", response.data.username);
      localStorage.setItem("email", response.data.email);
      localStorage.setItem("role", response.data.role);

      if (response.data.role === "ADMIN") {
        navigate("/admin");
      } else {
        navigate("/dashboard");
      }
    } catch (error) {
      console.log(error);
      // alert("Login Failed");
    }
  };

  return (
    <div
      className="relative min-h-screen flex justify-center items-center bg-cover bg-center bg-no-repeat"
      style={{
        backgroundImage: `url(${bgImage})`,
      }}
    >
      {/* Dark Overlay */}
      <div className="absolute inset-0 bg-black/50"></div>

      {/* Login Card */}
      <div className="relative bg-white/95 backdrop-blur-md shadow-2xl rounded-3xl w-[420px] p-10">
        <div className="text-center mb-8">
          <h1 className="text-5xl font-bold mb-3">Welcome</h1>

          <p className="text-gray-500">
            Login to continue shopping
          </p>
        </div>

        <div className="space-y-5">
          <input
            type="email"
            placeholder="Enter email"
            className="border border-gray-300 w-full p-4 rounded-2xl outline-none focus:ring-2 focus:ring-black"
            value={email}
            onChange={(e) => setEmail(e.target.value)}
          />

          <input
            type="password"
            placeholder="Enter password"
            className="border border-gray-300 w-full p-4 rounded-2xl outline-none focus:ring-2 focus:ring-black"
            value={password}
            onChange={(e) => setPassword(e.target.value)}
          />

          <button
            onClick={handleLogin}
            className="bg-black hover:bg-gray-800 transition text-white w-full p-4 rounded-2xl text-lg font-semibold"
          >
            Login
          </button>
        </div>

        <p className="mt-8 text-center text-gray-600">
          New User?

          <Link
            to="/register"
            className="text-black font-bold ml-2 hover:underline"
          >
            Register
          </Link>
        </p>
      </div>
    </div>
  );
}

export default Login;