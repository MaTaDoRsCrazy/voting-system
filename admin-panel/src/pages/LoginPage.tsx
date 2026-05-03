import { LockOutlined, MailOutlined } from "@ant-design/icons";
import { Alert, Button, Card, Form, Input, Typography, message } from "antd";
import { useState } from "react";
import { useLocation, useNavigate } from "react-router-dom";
import { loginAdmin } from "../api/auth";
import { useAuth } from "../store/AuthContext";

interface LoginValues {
  email: string;
  password: string;
}

export function LoginPage() {
  const navigate = useNavigate();
  const location = useLocation();
  const { signIn } = useAuth();
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);

  return (
    <div className="login-page">
      <div className="login-hero">
        <Typography.Title>Voting control center</Typography.Title>
        <Typography.Paragraph>
          Manage polls, moderation, and results from one place. This admin panel uses the same
          secure backend as the mobile app.
        </Typography.Paragraph>
      </div>

      <Card className="login-card">
        <Typography.Title level={3}>Admin sign in</Typography.Title>
        <Typography.Paragraph type="secondary">
          Use an account with the <strong>ADMIN</strong> role.
        </Typography.Paragraph>

        {error ? <Alert type="error" showIcon message={error} className="login-alert" /> : null}

        <Form<LoginValues>
          layout="vertical"
          onFinish={async (values) => {
            try {
              setLoading(true);
              setError(null);
              const response = await loginAdmin(values.email, values.password);
              if (response.user.role !== "ADMIN") {
                throw new Error("This account does not have admin access");
              }
              signIn(response);
              message.success("Welcome back");
              const from = (location.state as { from?: { pathname?: string } } | null)?.from
                ?.pathname;
              navigate(from ?? "/dashboard", { replace: true });
            } catch (caught) {
              const text = caught instanceof Error ? caught.message : "Unable to sign in";
              setError(text);
            } finally {
              setLoading(false);
            }
          }}
        >
          <Form.Item
            name="email"
            label="Email"
            rules={[{ required: true, message: "Enter admin email" }]}
          >
            <Input prefix={<MailOutlined />} placeholder="admin@example.com" />
          </Form.Item>

          <Form.Item
            name="password"
            label="Password"
            rules={[{ required: true, message: "Enter password" }]}
          >
            <Input.Password prefix={<LockOutlined />} placeholder="Password" />
          </Form.Item>

          <Button type="primary" htmlType="submit" loading={loading} block size="large">
            Sign in
          </Button>
        </Form>
      </Card>
    </div>
  );
}
