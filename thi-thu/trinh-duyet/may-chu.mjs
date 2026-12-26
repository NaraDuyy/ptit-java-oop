// May chu tinh de thu tren may nay (CheerpJ can Range). Chay: node may-chu.mjs
import http from 'node:http'; import fs from 'node:fs'; import path from 'node:path';
const goc = path.resolve(import.meta.dirname, 'ra'), kieu = {'.html':'text/html; charset=utf-8','.js':'text/javascript','.json':'application/json'};
http.createServer((q, r) => {
  const f = path.join(goc, decodeURIComponent(new URL(q.url, 'http://x').pathname).replace(/\/$/, '/index.html'));
  if (!f.startsWith(goc + path.sep) || !fs.existsSync(f) || !fs.statSync(f).isFile()) { r.writeHead(404); return r.end(); }
  const n = fs.statSync(f).size, h = {'Content-Type': kieu[path.extname(f)] || 'application/octet-stream', 'Accept-Ranges': 'bytes', 'Cache-Control': 'no-cache', 'Last-Modified': fs.statSync(f).mtime.toUTCString()};
  const m = /^bytes=(\d+)-(\d*)$/.exec(q.headers.range || '');
  const a = m ? +m[1] : 0, b = m && m[2] ? Math.min(+m[2], n - 1) : n - 1;
  if (m) h['Content-Range'] = `bytes ${a}-${b}/${n}`;
  h['Content-Length'] = Math.max(0, b - a + 1); r.writeHead(m ? 206 : 200, h);
  if (q.method === 'HEAD' || n === 0) return r.end(); fs.createReadStream(f, {start: a, end: b}).pipe(r);
}).listen(8170, '127.0.0.1', () => console.log('http://127.0.0.1:8170'));
