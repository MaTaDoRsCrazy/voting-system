import {
  DashboardOutlined,
  FileTextOutlined,
  LogoutOutlined,
  TeamOutlined
} from "@ant-design/icons";
import { Button, Layout, Menu, Typography } from "antd";
import { Outlet, useLocation, useNavigate } from "react-router-dom";
import { logoutAdmin } from "../api/auth";
import { useAuth } from "../store/AuthContext";

const { Header, Sider, Content } = Layout;

export function AdminLayout() {
  const navigate = useNavigate();
  const location = useLocation();
  const { refreshToken, signOut, user } = useAuth();

  const selectedKey = location.pathname.startsWith("/polls")
    ? "/polls"
    : location.pathname.startsWith("/users")
      ? "/users"
      : location.pathname.startsWith("/logs")
        ? "/logs"
        : "/dashboard";

  return (
    <Layout className="app-shell">
      <Sider width={260} theme="light" className="sidebar">
        <div className="brand-block">
          <Typography.Title level={4} className="brand-title">
            Voting Admin
          </Typography.Title>
          <Typography.Text type="secondary">
            Control room for polls and users
          </Typography.Text>
        </div>

        <Menu
          mode="inline"
          selectedKeys={[selectedKey]}
          items={[
            { key: "/dashboard", icon: <DashboardOutlined />, label: "Dashboard" },
            { key: "/polls", icon: <FileTextOutlined />, label: "Polls" },
            { key: "/users", icon: <TeamOutlined />, label: "Users" }
          ]}
          onClick={({ key }) => navigate(key)}
        />
      </Sider>

      <Layout>
        <Header className="topbar">
          <div>
            <Typography.Text strong>{user?.fullName}</Typography.Text>
            <Typography.Text type="secondary" className="role-badge">
              {user?.role}
            </Typography.Text>
          </div>
          <Button
            icon={<LogoutOutlined />}
            onClick={async () => {
              if (refreshToken) {
                await logoutAdmin(refreshToken).catch(() => undefined);
              }
              signOut();
              navigate("/login", { replace: true });
            }}
          >
            Logout
          </Button>
        </Header>
        <Content className="content-area">
          <Outlet />
        </Content>
      </Layout>
    </Layout>
  );
}
