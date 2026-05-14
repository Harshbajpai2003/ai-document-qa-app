import { useState, useRef } from "react";

import toast from "react-hot-toast";

import { uploadFile } from "../services/fileService";

import {
  askQuestion,
  generateSummary
} from "../services/chatService";

export default function Dashboard() {

  const [fileId, setFileId] = useState(null);

  const [summary, setSummary] =
    useState("");

  const [question, setQuestion] =
    useState("");

  const [messages, setMessages] =
    useState([]);

  const [timestamps, setTimestamps] =
    useState({
      startSecond: 0,
      endSecond: 0,
    });

  const [mediaUrl, setMediaUrl] =
    useState("");

  const mediaRef = useRef();

  const handleUpload = async (e) => {

    const file = e.target.files[0];

    if (!file) return;

    try {

      const data =
        await uploadFile(file);

      setFileId(data.fileId);

      setMediaUrl(
        URL.createObjectURL(file)
      );

      toast.success("Upload successful");

    } catch {

      toast.error("Upload failed");
    }
  };

  const handleSummary = async () => {

    try {

      const data =
        await generateSummary(fileId);

      setSummary(data.summary);

    } catch {

      toast.error("Summary failed");
    }
  };

  const handleAsk = async () => {

    if (!question) return;

    const userMessage = {
      role: "user",
      content: question,
    };

    setMessages(prev => [
      ...prev,
      userMessage,
    ]);

    try {

      const data =
        await askQuestion({
          fileId,
          question,
        });

      const aiMessage = {
        role: "assistant",
        content: data.answer,
      };

      setMessages(prev => [
        ...prev,
        aiMessage,
      ]);

      setTimestamps({
        startSecond:
          data.startSecond,
        endSecond:
          data.endSecond,
      });

      setQuestion("");

    } catch {

      toast.error("AI failed");
    }
  };

  const playTimestamp = () => {

    if (!mediaRef.current) return;

    mediaRef.current.currentTime =
      timestamps.startSecond;

    mediaRef.current.play();
  };

  return (
    <div className="min-h-screen bg-slate-900 text-white">

      <div className="max-w-7xl mx-auto p-8">

        <h1 className="text-5xl font-bold mb-8">
          AI Multimedia Q&A
        </h1>

        <div className="grid grid-cols-1 lg:grid-cols-2 gap-8">

          {/* LEFT PANEL */}
          <div>

            <div className="bg-slate-800 p-6 rounded-xl">

              <h2 className="text-2xl mb-4">
                Upload File
              </h2>

              <input
                type="file"
                onChange={handleUpload}
                className="mb-4"
              />

              <button
                onClick={handleSummary}
                className="bg-purple-600 px-4 py-2 rounded"
              >
                Generate Summary
              </button>

            </div>

            <div className="bg-slate-800 p-6 rounded-xl mt-6">

              <h2 className="text-2xl mb-4">
                Summary
              </h2>

              <p className="whitespace-pre-wrap">
                {summary}
              </p>

            </div>

            {mediaUrl && (
              <div className="bg-slate-800 p-6 rounded-xl mt-6">

                <h2 className="text-2xl mb-4">
                  Media Player
                </h2>

                <video
                  ref={mediaRef}
                  src={mediaUrl}
                  controls
                  className="w-full rounded"
                />

                <button
                  onClick={playTimestamp}
                  className="bg-red-600 px-4 py-2 rounded mt-4"
                >
                  Play Relevant Segment
                </button>

              </div>
            )}

          </div>

          {/* RIGHT PANEL */}
          <div className="bg-slate-800 p-6 rounded-xl flex flex-col">

            <h2 className="text-2xl mb-4">
              AI Chat
            </h2>

            <div className="flex-1 overflow-y-auto h-[500px]">

              {messages.map((msg, index) => (

                <div
                  key={index}
                  className={`mb-4 ${
                    msg.role === "user"
                      ? "text-right"
                      : "text-left"
                  }`}
                >

                  <div
                    className={`inline-block px-4 py-3 rounded-xl max-w-lg ${
                      msg.role === "user"
                        ? "bg-blue-600"
                        : "bg-slate-700"
                    }`}
                  >

                    {msg.content}

                  </div>

                </div>
              ))}

            </div>

            <div className="mt-4 flex gap-4">

              <input
                type="text"
                placeholder="Ask a question..."
                value={question}
                onChange={(e) =>
                  setQuestion(
                    e.target.value
                  )
                }
                className="flex-1 p-3 rounded bg-slate-700"
              />

              <button
                onClick={handleAsk}
                className="bg-green-600 px-6 rounded"
              >
                Send
              </button>

            </div>

          </div>

        </div>

      </div>

    </div>
  );
}