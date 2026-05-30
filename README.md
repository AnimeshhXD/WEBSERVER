# Java Web Server Examples

This project contains three small Java socket server implementations that demonstrate different ways to handle client connections:

- `SingleThreaded`: handles one client at a time.
- `MultiThreaded`: creates a new thread for every connected client.
- `ThreadPool`: uses a fixed-size thread pool to handle clients more efficiently.

All examples listen on port `8010`.

## Project Structure

```text
WEBSERVER/
├── SingleThreaded/
│   └── server.java
├── MultiThreaded/
│   ├── server.java
│   └── client.java
├── ThreadPool/
│   └── Server.java
└── README.md
```

## Requirements

- Java JDK 8 or newer
- A terminal or command prompt

Check your Java installation:

```bash
java -version
javac -version
```

## Compile the Project

From the project root:

```bash
javac SingleThreaded/server.java
javac MultiThreaded/server.java MultiThreaded/client.java
javac ThreadPool/Server.java
```

## Run the Servers

Run only one server at a time because all servers use the same port, `8010`.

### Single-Threaded Server

```bash
java SingleThreaded.server
```

This server accepts one client connection at a time and returns a simple HTTP-style text response.

You can test it in a browser or with:

```bash
curl http://localhost:8010
```

### Multi-Threaded Server

```bash
java MultiThreaded.server
```

This server creates a new Java thread for each client connection.

To send multiple client requests, open another terminal and run:

```bash
java MultiThreaded.client
```

The client creates 100 client threads and connects them to the server.

### Thread Pool Server

```bash
java ThreadPool.Server
```

This server uses an `ExecutorService` with a fixed thread pool. In the current code, the pool size is set to `100`.

You can test it with the multi-threaded client:

```bash
java MultiThreaded.client
```

## How It Works

### SingleThreaded

The single-threaded server waits for a connection, processes it, closes it, and then waits for the next connection. This is simple, but slow when many clients connect at the same time.

### MultiThreaded

The multi-threaded server accepts each client connection and immediately starts a new `Thread` to handle that client. This allows multiple clients to be served at once, but creating too many threads can use a lot of system resources.

### ThreadPool

The thread pool server accepts client connections and passes each one to a fixed-size pool of worker threads. This is usually better than creating unlimited threads because it limits resource usage while still supporting concurrent clients.

## Notes

- The server timeout is currently set with `setSoTimeout`.
- If port `8010` is already in use, stop the running server before starting another one.
- The generated `.class` files are compiled Java bytecode and can be recreated using `javac`.

## Possible Improvements

- Add command-line arguments for port number and thread pool size.
- Add better HTTP request parsing.
- Return HTML instead of plain text.
- Close client sockets explicitly in the multi-threaded and thread-pool handlers.
- Add logging and error handling for production-style behavior.
