import { useEffect, useState } from "react"
import Navbar from "../components/Navbar"
import API from "../services/api"

function Products() {

  const [products, setProducts] = useState([])

  const [selectedProductId, setSelectedProductId] = useState(null)

  const [quantity, setQuantity] = useState(1)

  const [errorMessage, setErrorMessage] = useState("")

  // FETCH PRODUCTS

  const fetchProducts = async () => {

    try {

      const response = await API.get("/products")

      console.log(response.data)

      setProducts(response.data)

    } catch(error) {

      console.log(error)

      alert("Failed To Fetch Products")
    }
  }

  // OPEN ORDER POPUP

  const openOrderBox = (productId) => {

    setSelectedProductId(productId)

    setQuantity(1)

    setErrorMessage("")
  }

  // CREATE ORDER

  const createOrder = async () => {

    setErrorMessage("")

    try {

      const orderData = {

        userEmail: localStorage.getItem("email"),

        productId: selectedProductId,

        quantity: Number(quantity)
      }

      console.log(orderData)

      const response = await API.post("/orders", orderData)

      console.log(response.data)

      // alert("Order Created Successfully")

      setSelectedProductId(null)

      fetchProducts()

    } catch(error) {

      console.log(error)

      console.log(error.response)

      console.log(error.response?.data)

      let message = "Failed To Create Order"

      // STRING RESPONSE
      if(typeof error.response?.data === "string") {

        message = error.response.data
      }

      // JSON MESSAGE RESPONSE
      else if(error.response?.data?.message) {

        message = error.response.data.message
      }

      // ERROR FIELD RESPONSE
      else if(error.response?.data?.error) {

        message = error.response.data.error
      }

      setErrorMessage(message)
    }
  }

  useEffect(() => {

    fetchProducts()

  }, [])

  return (

    <div className="min-h-screen bg-gray-100">

      <Navbar />

      <div className="p-10">

        {/* HEADER */}

        <div className="flex justify-between items-center mb-10">

          <div>

            <h1 className="text-5xl font-bold">
              Products
            </h1>

            <p className="text-gray-500 mt-2">
              Explore and purchase products
            </p>

          </div>

          <div className="bg-black text-white px-6 py-4 rounded-2xl shadow-lg">

            <p className="text-sm">
              Total Products
            </p>

            <h2 className="text-3xl font-bold">
              {products.length}
            </h2>

          </div>

        </div>

        {/* PRODUCTS */}

        <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-8">

          {
            products.map((product) => (

              <div
                key={product.id}
                className="bg-white rounded-3xl shadow-lg p-6 hover:shadow-2xl transition duration-300"
              >

                <div className="flex justify-between items-center mb-4">

                  <h2 className="text-2xl font-bold">
                    {product.productName}
                  </h2>

                  <div className="bg-green-100 text-green-600 px-3 py-1 rounded-full text-sm font-semibold">

                    In Stock

                  </div>

                </div>

                <p className="text-4xl font-bold text-black mt-4">

                  ₹ {product.price}

                </p>

                <p className="text-gray-500 mt-3">

                  Available Quantity :

                  <span className="font-bold text-black ml-2">

                    {product.quantity}

                  </span>

                </p>

                <button
                  onClick={() => openOrderBox(product.id)}
                  className="bg-black hover:bg-gray-800 transition text-white w-full py-3 rounded-2xl mt-6 font-semibold"
                >
                  Buy Now
                </button>

              </div>
            ))
          }

        </div>

      </div>

      {/* POPUP */}

      {
        selectedProductId && (

          <div className="fixed top-40 left-[38%] z-50">

            <div className="bg-white border p-8 rounded-3xl shadow-2xl w-[400px]">

              <h2 className="text-3xl font-bold mb-6 text-center">
                Select Quantity
              </h2>

              <input
                type="number"
                min="1"
                value={quantity}
                onChange={(e) => setQuantity(e.target.value)}
                className="border border-gray-300 w-full p-4 rounded-2xl outline-none focus:ring-2 focus:ring-black mb-5"
              />

              {/* ERROR MESSAGE */}

              {
                errorMessage && (

                  <p className="bg-red-100 text-red-600 p-4 rounded-2xl mb-5 font-semibold text-center">

                    {errorMessage}

                  </p>
                )
              }

              <div className="flex gap-4">

                <button
                  onClick={createOrder}
                  className="bg-black hover:bg-gray-800 transition text-white py-3 rounded-2xl w-full font-semibold"
                >
                  Place Order
                </button>

                <button
                  onClick={() => {

                    setSelectedProductId(null)

                    setErrorMessage("")
                  }}
                  className="bg-red-500 hover:bg-red-600 transition text-white py-3 rounded-2xl w-full font-semibold"
                >
                  Cancel
                </button>

              </div>

            </div>

          </div>
        )
      }

    </div>
  )
}

export default Products