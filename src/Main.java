void main() throws IOException {
    try (Socket socket = new Socket("localhost", 1024)) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        String line;
        while ((line = bufferedReader.readLine()) != null) {
            IO.println(line);
        }
    }
}
