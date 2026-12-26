// Tao trang tinh trong trinh-duyet/ra tu web/ va kho/. Chay: node dong-goi.mjs (can JDK 17 tro len)
import fs from 'node:fs'; import path from 'node:path'; import {execFileSync} from 'node:child_process';
const o = import.meta.dirname, g = path.join(o, '..'), ra = path.join(o, 'ra'), lop = path.join(o, 'lop');
const doc = (...p) => fs.readFileSync(path.join(...p), 'utf8');
fs.rmSync(ra, {recursive: true, force: true}); fs.mkdirSync(path.join(ra, 'bai'), {recursive: true});
execFileSync('javac', ['--release', '17', '-encoding', 'UTF-8', '-nowarn', '-d', lop, path.join(o, 'Hop.java'), path.join(o, 'CanhGio.java'), path.join(g, 'May.java')], {stdio: 'pipe'});
execFileSync('jar', ['cf', path.join(ra, 'hop.jar'), '-C', lop, '.'], {stdio: 'pipe'}); fs.rmSync(lop, {recursive: true});
const thay = (s, a, b) => { if (s.split(a).length !== 2) throw new Error('index.html da doi, khong tim thay: ' + a); return s.replace(a, () => b); };
let h = doc(g, 'web/index.html');
h = thay(h, "await fetch(u,o?{method:'POST',body:new URLSearchParams(o)}:undefined)", 'await mayCham(u,o)');
h = thay(h, "fetch('/de.json')", "fetch('de.json')");
h = h.replace('<script>', () => '<p style="text-align:center;font-size:13px;opacity:.7">Code chạy ngay trong trình duyệt của bạn. <a href="https://cheerpj.com" rel="noopener">Built with CheerpJ</a></p>\n<script src="cham.js"></script>\n<script>');
fs.writeFileSync(path.join(ra, 'index.html'), h);
fs.copyFileSync(path.join(g, 'web/de.json'), path.join(ra, 'de.json')); for (const x of ['cham.js', 'java.html']) fs.copyFileSync(path.join(o, x), path.join(ra, x));
let n = 0, b = 0;
for (const id of fs.readdirSync(path.join(g, 'kho'))) {
  const k = path.join(g, 'kho', id);
  const tests = fs.readdirSync(path.join(k, 'tests')).sort().map(t => {
    const d = path.join(k, 'tests', t), f = path.join(d, 'f');
    return {vao: doc(d, 'stdin'), tep: fs.existsSync(f) ? fs.readdirSync(f).sort().flatMap(x => [x, doc(f, x)]).join('\0') : '', ra: doc(d, 'out')};
  });
  const s = JSON.stringify({giai: doc(k, 'loigiai.java'), chinhxac: fs.existsSync(path.join(k, 'chinhxac')), tests});
  fs.writeFileSync(path.join(ra, 'bai', id + '.json'), s); n++; b += Buffer.byteLength(s);
}
console.log(`${n} bai, ${(b / 1e6).toFixed(1)} MB -> ${ra}`);
