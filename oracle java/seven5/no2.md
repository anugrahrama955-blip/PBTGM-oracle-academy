| Kode | Selalu Compile, Kadang Compile, atau Tidak Compile? | Alasan Singkat |
| :--- | :--- | :--- |
| `a = new B();` | **Selalu Compile** | `B` mengimplementasikan interface `A` (`B` adalah subtype dari `A`). |
| `d = new C();` | **Tidak Compile** | `D` adalah subclass dari `C`; superclass `C` tidak bisa langsung di-assign ke tipe `D`. |
| `b.methodA();` | **Selalu Compile** | `B` mengimplementasikan interface `A` yang mendefinisikan `methodA()`. |
| `e.methodA();` | **Selalu Compile** | `E` mewarisi dari `B`, sehingga memiliki akses ke `methodA()`. |
| `c = new C();` | **Tidak Compile** | `C` adalah `abstract class`, tidak dapat diinstansiasi langsung dengan `new C()`. |
```[cite: 1]