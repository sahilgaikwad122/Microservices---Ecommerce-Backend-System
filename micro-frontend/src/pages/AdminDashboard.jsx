import { useEffect, useState } from "react"
import Navbar from "../components/Navbar"
import API from "../services/api"

function AdminDashboard() {

  const [activeTab, setActiveTab] = useState("products")

  const [products, setProducts] = useState([])
  const [users, setUsers] = useState([])
  const [orders, setOrders] = useState([])

  // FETCH PRODUCTS

  const fetchProducts = async () => {

    try {

      const response = await API.get("/products")

      setProducts(response.data)

    } catch (error) {

      console.log(error)
    }
  }

  // FETCH USERS

  const fetchUsers = async () => {

    try {

      // const response = await API.get("/users/getalluser")
      const response = await API.get("/auth/getAllUsers")


      setUsers(response.data)

    } catch (error) {

      console.log(error)
    }
  }

  // FETCH ORDERS

  const fetchOrders = async () => {

    try {

      const response = await API.get("/orders")

      setOrders(response.data)

    } catch (error) {

      console.log(error)
    }
  }

  const [showAddProduct, setShowAddProduct] = useState(false);

  const [productData, setProductData] = useState({
    productName: "",
    price: "",
    quantity: ""
  });

  const [image, setImage] = useState(null);

  const handleChange = (e) => {
    setProductData({
      ...productData,
      [e.target.name]: e.target.value,
    });
  };

  const handleAddProduct = async () => {

    const formData = new FormData();

    formData.append("productName", productData.productName);
    formData.append("price", productData.price);
    formData.append("quantity", productData.quantity);
    formData.append("image", image);

    try {

      await API.post("/products/addproduct", formData, {
        headers: {
          "Content-Type": "multipart/form-data"
        }
      });

      fetchProducts();

      setShowAddProduct(false);

    } catch (error) {

      console.log(error);

      alert("Failed to add product");
    }
  };

  const handleDelete = async (id) => {

  const confirmDelete = window.confirm(
    "Are you sure you want to delete this product?"
  );

  if (!confirmDelete) return;

  try {

    await API.delete(`/products/${id}`);

    alert("Product deleted successfully.");

    fetchProducts();

  } catch (error) {

    console.log(error);

    alert("Failed to delete product.");
  }
};

  useEffect(() => {

    fetchProducts()

    fetchUsers()

    fetchOrders()

  }, [])

  return (

    <div className="min-h-screen bg-gray-100">

      <Navbar />

      <div className="p-10">

        {/* HEADER */}

        <div className="flex justify-between items-center mb-10">

          <div>

            <h1 className="text-5xl font-bold text-black">
              Admin Dashboard
            </h1>

            <p className="text-gray-500 mt-3 text-lg">
              Manage your products, users and orders
            </p>

          </div>

          <div className="bg-black text-white px-8 py-5 rounded-3xl shadow-xl">

            <p className="text-sm text-gray-300">
              Welcome Admin
            </p>

            <h2 className="text-2xl font-bold mt-1">
              {localStorage.getItem("username")}
            </h2>

          </div>

        </div>

        {/* CARDS */}

        <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-8 mb-10">

          {/* PRODUCTS */}

          <div
            onClick={() => setActiveTab("products")}
            className="bg-white rounded-3xl p-8 shadow-lg cursor-pointer hover:shadow-2xl hover:scale-105 transition duration-300"
          >

            <div className="flex justify-between items-center">

              <div>

                <p className="text-gray-500 text-lg">
                  Total Products
                </p>

                <h2 className="text-5xl font-bold mt-3">
                  {products.length}
                </h2>

              </div>

              <div className="bg-black text-white w-16 h-16 rounded-2xl flex items-center justify-center text-3xl">
                📦
              </div>

            </div>

          </div>

          {/* USERS */}

          <div
            onClick={() => setActiveTab("users")}
            className="bg-white rounded-3xl p-8 shadow-lg cursor-pointer hover:shadow-2xl hover:scale-105 transition duration-300"
          >

            <div className="flex justify-between items-center">

              <div>

                <p className="text-gray-500 text-lg">
                  Total Users
                </p>

                <h2 className="text-5xl font-bold mt-3">
                  {users.length}
                </h2>

              </div>

              <div className="bg-blue-500 text-white w-16 h-16 rounded-2xl flex items-center justify-center text-3xl">
                👤
              </div>

            </div>

          </div>

          {/* ORDERS */}

          <div
            onClick={() => setActiveTab("orders")}
            className="bg-white rounded-3xl p-8 shadow-lg cursor-pointer hover:shadow-2xl hover:scale-105 transition duration-300"
          >

            <div className="flex justify-between items-center">

              <div>

                <p className="text-gray-500 text-lg">
                  Total Orders
                </p>

                <h2 className="text-5xl font-bold mt-3">
                  {orders.length}
                </h2>

              </div>

              <div className="bg-green-500 text-white w-16 h-16 rounded-2xl flex items-center justify-center text-3xl">
                🛒
              </div>

            </div>

          </div>

        </div>

        {/* DATA SECTION */}

        <div className="bg-white rounded-3xl shadow-xl p-8">

          {/* PRODUCTS TABLE */}

          {/* {
            activeTab === "products" && (

              <div>

                <div className="flex justify-between items-center mb-8">

                  <h2 className="text-3xl font-bold">
                    Product Details
                  </h2>

                  <button className="bg-black text-white px-6 py-3 rounded-2xl hover:bg-gray-800 transition">
                    Add Product
                  </button>

                </div>

                <div className="overflow-x-auto">

                  <table className="w-full border-collapse">

                    <thead>

                      <tr className="bg-gray-100 text-left">

                        <th className="p-4 rounded-l-2xl">ID</th>
                        <th className="p-4">Product</th>
                        <th className="p-4">Price</th>
                        <th className="p-4 rounded-r-2xl">Quantity</th>

                      </tr>

                    </thead>

                    <tbody>

                      {
                        products.map((product) => (

                          <tr
                            key={product.id}
                            className="border-b hover:bg-gray-50 transition"
                          >

                            <td className="p-4 font-semibold">
                              {product.id}
                            </td>

                            <td className="p-4">
                              {product.productName}
                            </td>

                            <td className="p-4">
                              ₹ {product.price}
                            </td>

                            <td className="p-4">
                              {product.quantity}
                            </td>

                          </tr>
                        ))
                      }

                    </tbody>

                  </table>

                </div>

              </div>
            )
          } */}

          {
            activeTab === "products" && (
              <div>

                <div className="flex justify-between items-center mb-8">

                  <h2 className="text-3xl font-bold">
                    Product Details
                  </h2>

                  <button
                    onClick={() => setShowAddProduct(true)}
                    className="bg-black text-white px-6 py-3 rounded-2xl hover:bg-gray-800 transition"
                  >
                    Add Product
                  </button>

                </div>

                {/* ADD PRODUCT MODAL */}

                {showAddProduct && (

                  <div className="fixed inset-0 bg-black/50 flex justify-center items-center z-50">

                    <div className="bg-white rounded-3xl shadow-2xl w-[500px] p-8">

                      <h2 className="text-3xl font-bold mb-6">
                        Add Product
                      </h2>

                      <div className="space-y-5">

                        <input
                          type="text"
                          name="productName"
                          placeholder="Product Name"
                          value={productData.productName}
                          onChange={handleChange}
                          className="border w-full p-3 rounded-xl"
                        />

                        <input
                          type="number"
                          name="price"
                          placeholder="Price"
                          value={productData.price}
                          onChange={handleChange}
                          className="border w-full p-3 rounded-xl"
                        />

                        <input
                          type="number"
                          name="quantity"
                          placeholder="Quantity"
                          value={productData.quantity}
                          onChange={handleChange}
                          className="border w-full p-3 rounded-xl"
                        />

                        <input
                          type="file"
                          accept="image/*"
                          onChange={(e) => setImage(e.target.files[0])}
                          className="border w-full p-3 rounded-xl"
                        />

                        {/* IMAGE PREVIEW */}

                        {image && (

                          <img
                            src={URL.createObjectURL(image)}
                            alt="preview"
                            className="w-40 h-40 rounded-xl object-cover mx-auto"
                          />

                        )}

                        <div className="flex justify-end gap-4">

                          <button
                            onClick={() => setShowAddProduct(false)}
                            className="bg-gray-300 px-5 py-2 rounded-xl"
                          >
                            Cancel
                          </button>

                          <button
                            onClick={handleAddProduct}
                            className="bg-black text-white px-5 py-2 rounded-xl"
                          >
                            Save Product
                          </button>

                        </div>

                      </div>

                    </div>

                  </div>

                )}

                <div className="overflow-x-auto">

                  <table className="w-full border-collapse">

                    <thead>

                      <tr className="bg-gray-100 text-left">

                        <th className="p-4 rounded-l-2xl">ID</th>

                        <th className="p-4">
                          Image
                        </th>

                        <th className="p-4">
                          Product
                        </th>

                        <th className="p-4">
                          Price
                        </th>

                        <th className="p-4 rounded-r-2xl">
                          Quantity
                        </th>

                        <th className="p-4 rounded-r-2xl text-center">
                          Action
                        </th>

                      </tr>

                    </thead>

                    <tbody>

                      {

                        products.map((product) => (

                          <tr
                            key={product.id}
                            className="border-b hover:bg-gray-50"
                          >

                            <td className="p-4">
                              {product.id}
                            </td>

                            <td className="p-4">

                              <img
                                src={`http://localhost:8082/uploads/${product.imageName}`}
                                className="w-16 h-16 rounded-lg object-cover"
                                alt=""
                              />

                            </td>

                            <td className="p-4">
                              {product.productName}
                            </td>

                            <td className="p-4">
                              ₹ {product.price}
                            </td>

                            <td className="p-4">
                              {product.quantity}
                            </td>

                            <td className="p-4 text-center">

                              <button
                                onClick={() => handleDelete(product.id)}
                                className="bg-red-500 hover:bg-red-600 text-white px-4 py-2 rounded-xl transition"
                              >
                                Delete
                              </button>

                            </td>

                          </tr>

                        ))

                      }

                    </tbody>

                  </table>

                </div>

              </div>
            )
          }

          {/* USERS TABLE */}

          {
            activeTab === "users" && (

              <div>

                <h2 className="text-3xl font-bold mb-8">
                  User Details
                </h2>

                <div className="overflow-x-auto">

                  <table className="w-full border-collapse">

                    <thead>

                      <tr className="bg-gray-100 text-left">

                        <th className="p-4 rounded-l-2xl">ID</th>
                        <th className="p-4">Name</th>
                        <th className="p-4">Email</th>
                        {/* <th className="p-4 rounded-r-2xl">Mobile</th> */}

                      </tr>

                    </thead>

                    <tbody>

                      {
                        users.map((user) => (

                          <tr
                            key={user.id}
                            className="border-b hover:bg-gray-50 transition"
                          >

                            <td className="p-4 font-semibold">
                              {user.id}
                            </td>

                            <td className="p-4">
                              {user.username}
                            </td>

                            <td className="p-4">
                              {user.email}
                            </td>
                            {/* 
                            <td className="p-4">
                              {user.mobile}
                            </td> */}

                          </tr>
                        ))
                      }

                    </tbody>

                  </table>

                </div>

              </div>
            )
          }

          {/* ORDERS TABLE */}

          {
            activeTab === "orders" && (

              <div>

                <h2 className="text-3xl font-bold mb-8">
                  Order Details
                </h2>

                <div className="overflow-x-auto">

                  <table className="w-full border-collapse">

                    <thead>

                      <tr className="bg-gray-100 text-left">

                        <th className="p-4 rounded-l-2xl">Order ID</th>
                        <th className="p-4">Product</th>
                        <th className="p-4">User</th>
                        <th className="p-4">Quantity</th>
                        <th className="p-4 rounded-r-2xl">Total</th>

                      </tr>

                    </thead>

                    <tbody>

                      {
                        orders.map((order) => (

                          <tr
                            key={order.id}
                            className="border-b hover:bg-gray-50 transition"
                          >

                            <td className="p-4 font-semibold">
                              #{order.id}
                            </td>

                            <td className="p-4">
                              {order.productName}
                            </td>

                            <td className="p-4">
                              {order.userName}
                            </td>

                            <td className="p-4">
                              {order.quantity}
                            </td>

                            <td className="p-4 font-bold text-green-600">
                              ₹ {order.totalPrice}
                            </td>

                          </tr>
                        ))
                      }

                    </tbody>

                  </table>

                </div>

              </div>
            )
          }

        </div>

      </div>

    </div>
  )
}

export default AdminDashboard