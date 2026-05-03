import { Button, Card, Checkbox, DatePicker, Form, Input, Select, Space, message } from "antd";
import dayjs from "dayjs";
import { useState } from "react";
import type { Poll, PollType } from "../api/types";

interface PollFormValues {
  title: string;
  description?: string;
  type: PollType;
  isAnonymous: boolean;
  isPublic: boolean;
  showResults: boolean;
  showResultsAfterFinish: boolean;
  startsAt: dayjs.Dayjs;
  endsAt: dayjs.Dayjs;
  optionsText: string;
}

interface PollFormProps {
  title: string;
  submitLabel: string;
  initialPoll?: Poll;
  onSubmit: (payload: {
    title: string;
    description?: string;
    type: PollType;
    isAnonymous: boolean;
    isPublic: boolean;
    showResults: boolean;
    showResultsAfterFinish: boolean;
    startsAt: string;
    endsAt: string;
    options: string[];
  }) => Promise<void>;
}

export function PollForm({ title, submitLabel, initialPoll, onSubmit }: PollFormProps) {
  const [form] = Form.useForm<PollFormValues>();
  const [saving, setSaving] = useState(false);

  const initialValues: Partial<PollFormValues> = initialPoll
    ? {
        title: initialPoll.title,
        description: initialPoll.description ?? undefined,
        type: initialPoll.type,
        isAnonymous: initialPoll.isAnonymous,
        isPublic: initialPoll.isPublic,
        showResults: initialPoll.showResults,
        showResultsAfterFinish: initialPoll.showResultsAfterFinish,
        startsAt: dayjs(initialPoll.startsAt),
        endsAt: dayjs(initialPoll.endsAt),
        optionsText: initialPoll.options.map((option) => option.text).join("\n")
      }
    : {
        type: "SINGLE_CHOICE",
        isAnonymous: false,
        isPublic: true,
        showResults: true,
        showResultsAfterFinish: false,
        optionsText: ""
      };

  return (
    <Card title={title} className="panel-card">
      <Form
        layout="vertical"
        form={form}
        initialValues={initialValues}
        onFinish={async (values) => {
          const options = values.optionsText.split("\n").map((item) => item.trim()).filter(Boolean);

          if (options.length < 2) {
            message.error("Add at least two options");
            return;
          }

          try {
            setSaving(true);
            await onSubmit({
              title: values.title.trim(),
              description: values.description?.trim() || undefined,
              type: values.type,
              isAnonymous: values.isAnonymous,
              isPublic: values.isPublic,
              showResults: values.showResults,
              showResultsAfterFinish: values.showResultsAfterFinish,
              startsAt: values.startsAt.toISOString(),
              endsAt: values.endsAt.toISOString(),
              options
            });
          } finally {
            setSaving(false);
          }
        }}
      >
        <Form.Item
          name="title"
          label="Title"
          rules={[{ required: true, message: "Enter poll title" }]}
        >
          <Input placeholder="Choose group leader" />
        </Form.Item>

        <Form.Item name="description" label="Description">
          <Input.TextArea rows={4} placeholder="Add a short explanation for voters" />
        </Form.Item>

        <Form.Item
          name="type"
          label="Poll type"
          rules={[{ required: true, message: "Choose poll type" }]}
        >
          <Select
            options={[
              { label: "Single choice", value: "SINGLE_CHOICE" },
              { label: "Multiple choice", value: "MULTIPLE_CHOICE" }
            ]}
          />
        </Form.Item>

        <Space size={16} wrap className="checkbox-grid">
          <Form.Item name="isAnonymous" valuePropName="checked" noStyle>
            <Checkbox>Anonymous voting</Checkbox>
          </Form.Item>
          <Form.Item name="isPublic" valuePropName="checked" noStyle>
            <Checkbox>Public access</Checkbox>
          </Form.Item>
          <Form.Item name="showResults" valuePropName="checked" noStyle>
            <Checkbox>Show results</Checkbox>
          </Form.Item>
          <Form.Item name="showResultsAfterFinish" valuePropName="checked" noStyle>
            <Checkbox>Show results only after finish</Checkbox>
          </Form.Item>
        </Space>

        <div className="date-grid">
          <Form.Item
            name="startsAt"
            label="Start date"
            rules={[{ required: true, message: "Choose start date" }]}
          >
            <DatePicker showTime className="full-width" format="YYYY-MM-DD HH:mm" />
          </Form.Item>
          <Form.Item
            name="endsAt"
            label="End date"
            rules={[{ required: true, message: "Choose end date" }]}
          >
            <DatePicker showTime className="full-width" format="YYYY-MM-DD HH:mm" />
          </Form.Item>
        </div>

        <Form.Item
          name="optionsText"
          label="Options"
          rules={[{ required: true, message: "Add voting options" }]}
          extra="Enter one option per line"
        >
          <Input.TextArea rows={8} placeholder={"Ivanov\nPetrov\nSidorov"} />
        </Form.Item>

        <Button type="primary" htmlType="submit" loading={saving}>
          {submitLabel}
        </Button>
      </Form>
    </Card>
  );
}
