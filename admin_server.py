import http.server
import socketserver
import urllib.request
import urllib.error
import json
import sys
import os

PORT = 8000
SUPABASE_URL = "https://ijjwvubddbtwdedqtixs.supabase.co"

class AdminHandler(http.server.SimpleHTTPRequestHandler):
    def do_GET(self):
        if self.path == "/" or self.path == "/admin":
            self.path = "/supabase_admin_panel.html"
            return super().do_GET()
        elif self.path.startswith("/api/proxy/"):
            self.handle_proxy("GET")
        else:
            return super().do_GET()

    def do_POST(self):
        if self.path.startswith("/api/proxy/"):
            self.handle_proxy("POST")
        else:
            self.send_error(404)

    def do_PUT(self):
        if self.path.startswith("/api/proxy/"):
            self.handle_proxy("PUT")
        else:
            self.send_error(404)

    def do_DELETE(self):
        if self.path.startswith("/api/proxy/"):
            self.handle_proxy("DELETE")
        else:
            self.send_error(404)

    def handle_proxy(self, method):
        # Extract target path after /api/proxy/
        # e.g., /api/proxy/auth/v1/admin/users -> /auth/v1/admin/users
        target_path = self.path[len("/api/proxy"):]
        target_url = SUPABASE_URL + target_path

        # Read request body if any
        content_length = int(self.headers.get('Content-Length', 0))
        body = self.rfile.read(content_length) if content_length > 0 else None

        # Extract authorization / apikey headers
        api_key = self.headers.get('x-api-key') or self.headers.get('apikey') or ""
        auth_header = self.headers.get('Authorization') or f"Bearer {api_key}"

        req = urllib.request.Request(target_url, data=body, method=method)
        req.add_header('apikey', api_key)
        req.add_header('Authorization', auth_header)
        req.add_header('Content-Type', 'application/json')

        try:
            with urllib.request.urlopen(req) as resp:
                resp_data = resp.read()
                self.send_response(resp.status)
                self.send_header('Content-Type', 'application/json')
                self.send_header('Access-Control-Allow-Origin', '*')
                self.end_headers()
                self.wfile.write(resp_data)
        except urllib.error.HTTPError as e:
            err_data = e.read()
            self.send_response(e.code)
            self.send_header('Content-Type', 'application/json')
            self.send_header('Access-Control-Allow-Origin', '*')
            self.end_headers()
            self.wfile.write(err_data)
        except Exception as e:
            err_json = json.dumps({"message": str(e)}).encode('utf-8')
            self.send_response(500)
            self.send_header('Content-Type', 'application/json')
            self.send_header('Access-Control-Allow-Origin', '*')
            self.end_headers()
            self.wfile.write(err_json)

    def do_OPTIONS(self):
        self.send_response(200)
        self.send_header('Access-Control-Allow-Origin', '*')
        self.send_header('Access-Control-Allow-Methods', 'GET, POST, PUT, DELETE, OPTIONS')
        self.send_header('Access-Control-Allow-Headers', 'Content-Type, apikey, Authorization, x-api-key')
        self.end_headers()

if __name__ == "__main__":
    os.chdir(os.path.dirname(os.path.abspath(__file__)))
    socketserver.TCPServer.allow_reuse_address = True
    with socketserver.TCPServer(("", PORT), AdminHandler) as httpd:
        print(f"====================================================")
        print(f" RScan Admin Server running at: http://localhost:{PORT}")
        print(f" Press Ctrl+C to stop the server.")
        print(f"====================================================")
        try:
            httpd.serve_forever()
        except KeyboardInterrupt:
            print("\nServer stopped.")
