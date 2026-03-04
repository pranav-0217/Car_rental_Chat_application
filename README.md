# Zoomcar Chat Application (Java, TCP Sockets + MySQL)

This repo contains the Java source code extracted from the project report and organized into proper files/folders.

## What’s inside
- `ServerMain` / `Server` / `ServerWorker` : TCP chat server (supports login, direct messages, groups, text/file/image sending)
- `Zoomcar` / `Host` / `Customer` : MySQL DB access + model classes
- `ZoomcarProgram` : Starts the Swing UI (car display + customer signup/login workflow)

## How to run (quick)
### 1) Database
1. Start MySQL.
2. Run the SQL in `src/main/resources/schema.sql`.
3. Add hosts (at least 1) into `HOSTS` table.

### 2) Configure DB credentials
`Zoomcar.java` reads DB credentials from environment variables:
- `ZOOMCAR_DB_URL` (default: `jdbc:mysql://127.0.0.1:3306/ZOOMCAR`)
- `ZOOMCAR_DB_USER` (default: `root`)
- `ZOOMCAR_DB_PASS` (default: empty)

Example (PowerShell):
```powershell
$env:ZOOMCAR_DB_PASS="your_mysql_password"
```

### 3) Compile + run
From the repo root:

**Compile**
```bash
javac -d out $(find src/main/java -name "*.java")
```

**Run server**
```bash
java -cp out chatapplication.ServerMain
```

**Run UI**
```bash
java -cp out chatapplication.ZoomcarProgram
```

## Chat commands (from a client like telnet/netcat)
- `login <username> <password>`
- `msg <receiverUsername> <message...>`
- `join #groupname`
- `msg #groupname <message...>`
- `leave #groupname`
- `sentText <filepath> <receiverfilepath> <receiverusername>`
- `sentImage <filepath> <receiverfilepath> <receiverusername>`
- `quit` / `logoff`

> Note: For DB operations to work at runtime, you need MySQL running and reachable.
