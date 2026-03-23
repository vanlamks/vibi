Frontend README — Gọi API Backend an toàn

1) Nguyên tắc
- Thực hiện validation client-side để nâng trải nghiệm, nhưng luôn validate ở server-side.
- Tránh đưa dữ liệu nhạy cảm vào URL (sử dụng body + HTTPS).

2) Ví dụ fetch (POST user)

```javascript
async function addUser(username, password) {
  // client-side basic validation
  if (!username || username.length > 50) throw new Error('Invalid username');

  const resp = await fetch('/api/users', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ username, password })
  });
  return resp.json();
}
```

3) XSS và encoding
- Khi render dữ liệu từ server vào HTML, luôn escape/encode (use textContent or templating engine auto-escape).

4) CSRF
- Nếu dùng cookie-based auth, đảm bảo backend cung cấp CSRF token và frontend gửi header `X-CSRF-Token`.
