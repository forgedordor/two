package j$.util;

/* renamed from: j$.util.u, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public class C0180u extends C0044m implements java.util.Set, Set {
    private static final long serialVersionUID = -9215047833775013803L;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        return obj == this || this.a.equals(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.a.hashCode();
    }
}
