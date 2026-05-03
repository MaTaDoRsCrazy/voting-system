import ReactDOM from "react-dom/client";
import { BrowserRouter } from "react-router-dom";
import { ConfigProvider } from "antd";
import "antd/dist/reset.css";
import "./styles.css";
import { App } from "./App";
import { AuthProvider } from "./store/AuthContext";

ReactDOM.createRoot(document.getElementById("root")!).render(
  <ConfigProvider
    theme={{
      token: {
        colorPrimary: "#125b50",
        colorInfo: "#125b50",
        colorBgBase: "#f6f1e9",
        borderRadius: 14,
        fontFamily: "'Segoe UI', sans-serif"
      }
    }}
  >
    <BrowserRouter>
      <AuthProvider>
        <App />
      </AuthProvider>
    </BrowserRouter>
  </ConfigProvider>
);
