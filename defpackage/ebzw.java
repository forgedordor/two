package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ebzw implements ebzy {
    private final String a;
    private final Map b = new HashMap();
    private final Map c = new HashMap();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ebzw(String str) {
        this.a = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebzx
    public final synchronized ebzu a(String str) {
        return (ebzu) this.b.get(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebzx
    public final synchronized ebzv b(String str) {
        return (ebzv) this.c.get(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebzv
    public final String c() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebzv
    public final synchronized List d() {
        return new ArrayList(this.b.values());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebzv
    public final synchronized List e() {
        return new ArrayList(this.c.values());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: g(Lebzu;)V */
    @Override // defpackage.ebzy
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final synchronized void g(ebzu ebzuVar) {
        this.b.put(ebzuVar.b(), ebzuVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: i(Lebzv;)V */
    @Override // defpackage.ebzy
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final synchronized void i(ebzv ebzvVar) {
        this.c.put(ebzvVar.c(), ebzvVar);
    }
}
