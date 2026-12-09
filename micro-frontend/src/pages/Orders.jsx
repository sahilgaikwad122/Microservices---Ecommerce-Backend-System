import { useEffect, useState } from "react"
import Navbar from "../components/Navbar"
import API from "../services/api"
import { Link } from "react-router-dom";

function Orders() {

  const [orders, setOrders] = useState([])

  const [currentPage, setCurrentPage] = useState(1)

  const ordersPerPage = 6

  const fetchOrders = async () => {

    try {

      // const response = await API.get("/orders")
            const response = await API.get("/orders/myorders")


      console.log(response.data)

      setOrders(response.data)

    } catch (error) {

      console.log(error)

      alert("Failed To Fetch Orders")
    }
  }

  useEffect(() => {

    fetchOrders()

  }, [])

  // PAGINATION LOGIC

  const indexOfLastOrder = currentPage * ordersPerPage

  const indexOfFirstOrder =
    indexOfLastOrder - ordersPerPage

  const currentOrders =
    orders.slice(indexOfFirstOrder, indexOfLastOrder)

  const totalPages =
    Math.ceil(orders.length / ordersPerPage)

  return (

    <div className="min-h-screen bg-gray-100">

      <Navbar />

      <div className="p-10">

        <div className="flex justify-between items-center mb-10">

          <div>

            <h1 className="text-5xl font-bold">
              My Orders
            </h1>

            <p className="text-gray-500 mt-2">
              Track and manage your orders
            </p>

          </div>

          <div className="bg-black text-white px-6 py-4 rounded-2xl shadow-lg">

            <p className="text-sm">
              Total Orders
            </p>

            <h2 className="text-3xl font-bold">
              {orders.length}
            </h2>

          </div>

        </div>

        {
          currentOrders.length === 0
            ?
            (
              <div className="flex justify-center items-center h-96">

                <div className="bg-white p-10 rounded-3xl shadow-xl text-center">

                  <h2 className="text-3xl font-bold mb-3">
                    No Orders Found
                  </h2>

                  {/* <p className="text-gray-500">
                    Start purchasing products
                  </p> */}

                  <Link
                    to="/products"
                    className="inline-block mt-6 bg-black text-white px-6 py-3 rounded-xl hover:bg-gray-800 transition"
                  >
                    Browse Products
                  </Link>

                </div>

              </div>
            )
            :
            (
              <>

                <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-8">

                  {
                    currentOrders.map((order) => (

                      <div
                        key={order.id}
                        className="bg-white rounded-3xl shadow-lg p-6 hover:shadow-2xl transition duration-300"
                      >

                        <div className="flex justify-between items-center mb-5">

                          <div>

                            <p className="text-gray-500 text-sm">
                              ORDER ID
                            </p>

                            <h2 className="text-2xl font-bold">
                              #{order.id}
                            </h2>

                          </div>

                          <div className="bg-green-100 text-green-700 px-4 py-2 rounded-full text-sm font-semibold">

                            Success

                          </div>

                        </div>

                        <div className="space-y-3">

                          <div>

                            <p className="text-gray-500">
                              Product
                            </p>

                            <h3 className="text-xl font-semibold">
                              {order.productName}
                            </h3>

                          </div>

                          <div className="flex justify-between">

                            <div>

                              <p className="text-gray-500">
                                Quantity
                              </p>

                              <h3 className="font-bold text-lg">
                                {order.quantity}
                              </h3>

                            </div>

                            <div>

                              <p className="text-gray-500">
                                Price
                              </p>

                              <h3 className="font-bold text-lg text-green-600">
                                ₹ {order.totalPrice}
                              </h3>

                            </div>

                          </div>

                          <div>

                            <p className="text-gray-500">
                              Ordered By
                            </p>

                            <h3 className="font-semibold">
                              {order.userName}
                            </h3>
                            <h3 className="font-semibold">
                              {order.userEmail}
                            </h3>

                          </div>

                        </div>

                      </div>
                    ))
                  }

                </div>

                {/* PAGINATION */}

                <div className="flex justify-center items-center gap-3 mt-12">

                  <button
                    disabled={currentPage === 1}
                    onClick={() => setCurrentPage(currentPage - 1)}
                    className="bg-black text-white px-5 py-2 rounded-xl disabled:bg-gray-400"
                  >
                    Previous
                  </button>

                  {
                    [...Array(totalPages)].map((_, index) => (

                      <button
                        key={index}
                        onClick={() => setCurrentPage(index + 1)}
                        className={`px-4 py-2 rounded-xl font-semibold
                        
                        ${currentPage === index + 1
                            ?
                            "bg-black text-white"
                            :
                            "bg-white border"
                          }
                      `}
                      >
                        {index + 1}
                      </button>
                    ))
                  }

                  <button
                    disabled={currentPage === totalPages}
                    onClick={() => setCurrentPage(currentPage + 1)}
                    className="bg-black text-white px-5 py-2 rounded-xl disabled:bg-gray-400"
                  >
                    Next
                  </button>

                </div>

              </>
            )
        }

      </div>

    </div>
  )
}

export default Orders