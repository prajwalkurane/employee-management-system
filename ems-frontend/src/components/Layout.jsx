import { Outlet } from "react-router-dom";
import Sidebar from "./Sidebar";
import Navbar from "./Navbar";

function Layout() {
    return (
        <div className="d-flex">
            <Sidebar />
            <div className="flex-grow-1" style={{ minHeight: "100vh", background: "#f4f7fb" }}>
                <Navbar />
                <main style={{ padding: "24px", marginTop: "70px" }}>
                    <Outlet />
                </main>
            </div>
        </div>
    );
}

export default Layout;
