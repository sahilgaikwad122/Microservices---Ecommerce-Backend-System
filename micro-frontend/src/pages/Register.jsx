// import { useState } from "react"
// import { useNavigate, Link } from "react-router-dom"
// import API from "../services/api"

// function Register() {

//   const navigate = useNavigate()

//   const [formData, setFormData] = useState({

//     username: "",
//     email: "",
//     password: "",
//     role: "USER"
//   })

//   const handleChange = (e) => {

//     setFormData({

//       ...formData,
//       [e.target.name]: e.target.value
//     })
//   }

//   const handleRegister = async () => {

//     try {

//       const response = await API.post("/auth/register", formData)

//       console.log(response.data)

//       // alert("Registration Success")

//       navigate("/")

//     } catch(error) {

//       console.log(error)

//       // alert("Registration Failed")
//     }
//   }

//   return (

//     <div className="min-h-screen bg-gray-100 flex justify-center items-center">

//       <div className="bg-white shadow-2xl rounded-3xl w-[450px] p-10">

//         <div className="text-center mb-8">

//           <h1 className="text-5xl font-bold mb-3">
//             Create Account
//           </h1>

//           <p className="text-gray-500">
//             Register your account to continue
//           </p>

//         </div>

//         <div className="space-y-5">

//           <input
//             type="text"
//             name="username"
//             placeholder="Enter username"
//             className="border border-gray-300 w-full p-4 rounded-2xl outline-none focus:ring-2 focus:ring-black"
//             onChange={handleChange}
//           />

//           <input
//             type="email"
//             name="email"
//             placeholder="Enter email"
//             className="border border-gray-300 w-full p-4 rounded-2xl outline-none focus:ring-2 focus:ring-black"
//             onChange={handleChange}
//           />

//           <input
//             type="password"
//             name="password"
//             placeholder="Enter password"
//             className="border border-gray-300 w-full p-4 rounded-2xl outline-none focus:ring-2 focus:ring-black"
//             onChange={handleChange}
//           />

//           <select
//             name="role"
//             className="border border-gray-300 w-full p-4 rounded-2xl outline-none focus:ring-2 focus:ring-black"
//             onChange={handleChange}
//           >
//             <option value="USER">
//               USER
//             </option>

//             <option value="ADMIN">
//               ADMIN
//             </option>

//           </select>

//           <button
//             onClick={handleRegister}
//             className="bg-black hover:bg-gray-800 transition text-white w-full p-4 rounded-2xl text-lg font-semibold"
//           >
//             Register
//           </button>

//         </div>

//         <p className="mt-8 text-center text-gray-600">

//           Already have account ?

//           <Link
//             to="/"
//             className="text-black font-bold ml-2 hover:underline"
//           >
//             Login
//           </Link>

//         </p>

//       </div>

//     </div>
//   )
// }

// export default Register




import { useState } from "react";
import { useNavigate, Link } from "react-router-dom";
import API from "../services/api";
import bgImage from "../assets/login-bg-pic.jpg";

function Register() {
  const navigate = useNavigate();

  const [formData, setFormData] = useState({
    username: "",
    email: "",
    password: "",
    role: "USER",
  });

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value,
    });
  };

  const handleRegister = async () => {
    try {
      const response = await API.post("/auth/register", formData);

      console.log(response.data);

      // alert("Registration Success");

      navigate("/");
    } catch (error) {
      console.log(error);

      // alert("Registration Failed");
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

      {/* Register Card */}
      <div className="relative bg-white/95 backdrop-blur-md shadow-2xl rounded-3xl w-[450px] p-10">
        <div className="text-center mb-8">
          <h1 className="text-5xl font-bold mb-3">
            Create Account
          </h1>

          <p className="text-gray-500">
            Register your account to continue
          </p>
        </div>

        <div className="space-y-5">
          <input
            type="text"
            name="username"
            placeholder="Enter username"
            className="border border-gray-300 w-full p-4 rounded-2xl outline-none focus:ring-2 focus:ring-black"
            onChange={handleChange}
          />

          <input
            type="email"
            name="email"
            placeholder="Enter email"
            className="border border-gray-300 w-full p-4 rounded-2xl outline-none focus:ring-2 focus:ring-black"
            onChange={handleChange}
          />

          <input
            type="password"
            name="password"
            placeholder="Enter password"
            className="border border-gray-300 w-full p-4 rounded-2xl outline-none focus:ring-2 focus:ring-black"
            onChange={handleChange}
          />

          <select
            name="role"
            className="border border-gray-300 w-full p-4 rounded-2xl outline-none focus:ring-2 focus:ring-black"
            onChange={handleChange}
            defaultValue="USER"
          >
            <option value="USER">USER</option>
            <option value="ADMIN">ADMIN</option>
          </select>

          <button
            onClick={handleRegister}
            className="bg-black hover:bg-gray-800 transition text-white w-full p-4 rounded-2xl text-lg font-semibold"
          >
            Register
          </button>
        </div>

        <p className="mt-8 text-center text-gray-600">
          Already have an account?

          <Link
            to="/"
            className="text-black font-bold ml-2 hover:underline"
          >
            Login
          </Link>
        </p>
      </div>
    </div>
  );
}

export default Register;