// May cham chay ngay trong trinh duyet cua nguoi lam bai (CheerpJ + hop.jar). Khong gui code di dau ca.
const mayCham = (() => {
const HAN = 10000, HAN_NGAN = 2000;
const SO_LAN = 25; // Java trong trinh duyet hao bo nho dan, nen cu bay nhieu lan cham thi khoi dong lai
let khung = null, may = null, lan = 0;
/** Java nam trong mot iframe an, bo iframe di la don sach. */
function moMay() {
  khung?.remove();
  lan = 0;
  khung = document.createElement('iframe');
  khung.title = 'Java'; khung.tabIndex = -1; khung.setAttribute('aria-hidden', 'true');
  khung.style.cssText = 'position:fixed;left:-20px;width:10px;height:10px;border:0;visibility:hidden';
  const k = khung;
  const m = new Promise((ok, loi) => { k.onload = () => k.contentWindow.khoiDong().then(ok, loi); });
  k.src = 'java.html';
  document.body.append(k);
  m.catch(() => { if (may === m) may = null; }); // lan sau thu lai tu dau
  return may = m;
}
const layMay = () => may ?? moMay();
addEventListener('load', () => layMay().catch(() => {}));

const deBai = {};
const layDe = id => deBai[id] ??= fetch('bai/' + id + '.json').then(r => { if (!r.ok) throw new Error('Không tải được bài ' + id); return r.json(); }).catch(e => { delete deBai[id]; throw e; });
const goiTep = o => Object.entries(o).filter(([k]) => k.startsWith('file:')).flatMap(([k, v]) => [k.slice(5), v]).join('\0');
const lf = s => String(s ?? '').replace(/\r\n/g, '\n');

const tra = s => ({ok: true, text: async () => s, json: async () => JSON.parse(s)});
/** Thay cho fetch toi may cham: cung dia chi, cung dang ket qua. */
async function mayCham(u, o) {
  if (u.startsWith('/api/loigiai')) return tra((await layDe(new URLSearchParams(u.split('?')[1]).get('id'))).giai);
  try { return await cham(u, o); }
  finally { if (++lan >= SO_LAN) moMay(); }
}

async function cham(u, o) {
  let H = await layMay(), loi = String(await H.dich(lf(o.code)));
  if (loi.startsWith('LOI MAY CHAM')) { H = await moMay(); loi = String(await H.dich(lf(o.code))); }
  if (loi) return tra(JSON.stringify({ce: loi.slice(0, 4000)}));
  if (u === '/api/chay') return tra(String(await H.thu(lf(o.stdin), goiTep(o), HAN)));
  const d = await layDe(o.id), kq = [];
  let qua = 0;
  for (const t of d.tests) {
    // Doc file nhi phan (ObjectInputStream) trong trinh duyet cham hon nhieu, nen cho them gio
    const han = /(^|\0)[^\0]*\.bin\0/.test(t.tep) ? 3 * HAN : HAN;
    // Da qua gio 3 test thi rut ngan han de nguoi lam khong phai cho ca phut
    const r = String(await H.cham(t.vao, t.tep, t.ra, d.chinhxac, qua < 3 ? han : HAN_NGAN));
    if (r.startsWith('{"kq":"TLE"')) qua++;
    kq.push(r);
  }
  return tra('{' + await H.thongTin() + ',"tests":[' + kq.join(',') + ']}');
}
return mayCham;
})();
