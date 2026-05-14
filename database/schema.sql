CREATE TABLE users (
    id UUID PRIMARY KEY,
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50)
);

CREATE TABLE uploaded_files (
    id UUID PRIMARY KEY,
    file_name VARCHAR(255),
    file_type VARCHAR(255),
    file_path TEXT,
    uploaded_at TIMESTAMP,
    user_id UUID REFERENCES users(id)
);

CREATE TABLE transcripts (
    id UUID PRIMARY KEY,
    content TEXT,
    uploaded_file_id UUID REFERENCES uploaded_files(id)
);

CREATE TABLE summaries (
    id UUID PRIMARY KEY,
    summary_text TEXT,
    uploaded_file_id UUID REFERENCES uploaded_files(id)
);

CREATE TABLE chat_messages (
    id UUID PRIMARY KEY,
    question TEXT,
    answer TEXT,
    created_at TIMESTAMP
);

CREATE TABLE timestamp_references (
    id UUID PRIMARY KEY,
    topic VARCHAR(255),
    start_second INTEGER,
    end_second INTEGER,
    uploaded_file_id UUID REFERENCES uploaded_files(id)
);