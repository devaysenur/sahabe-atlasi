// Uygulamayı internetsiz açar. Dosyaları değiştirince sürüm numarasını artır.
const V='sahabe-v1',D=['./','manifest.webmanifest','ikon-180.png','ikon-192.png','ikon-512.png','f/amiri-arabic-700-normal.woff2','f/figtree-latin-400-normal.woff2','f/figtree-latin-600-normal.woff2','f/figtree-latin-700-normal.woff2','f/figtree-latin-ext-400-normal.woff2','f/figtree-latin-ext-600-normal.woff2','f/figtree-latin-ext-700-normal.woff2','f/gentium-book-plus-latin-700-normal.woff2','f/gentium-book-plus-latin-ext-700-normal.woff2'];
addEventListener('install',e=>e.waitUntil(caches.open(V).then(c=>c.addAll(D)).then(()=>skipWaiting())));
addEventListener('activate',e=>e.waitUntil(caches.keys().then(k=>Promise.all(k.filter(x=>x.startsWith('sahabe-')&&x!=V).map(x=>caches.delete(x)))).then(()=>clients.claim())));
addEventListener('fetch',e=>{
  if(e.request.method!='GET'||!e.request.url.startsWith(registration.scope))return;
  if(e.request.mode=='navigate') // sayfa: önce internet, olmazsa kayıtlı kopya
    e.respondWith(fetch(e.request).then(r=>{if(r.ok){const k=r.clone();e.waitUntil(caches.open(V).then(c=>c.put('./',k)))}return r}).catch(()=>caches.match('./')));
  else e.respondWith(caches.match(e.request).then(r=>r||fetch(e.request)));
});
