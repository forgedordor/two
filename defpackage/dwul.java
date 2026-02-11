package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dwul extends dwvh {
    public final int a;
    public final String b;
    public final ekgb c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dwul(int i, String str, ekgb ekgbVar) {
        this.a = i;
        this.b = str;
        this.c = ekgbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwvh
    public final int a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwvh
    public final ekgb b() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwvh
    public final String c() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dwvh) {
            dwvh dwvhVar = (dwvh) obj;
            if (this.a == dwvhVar.a() && this.b.equals(dwvhVar.c()) && ekjz.h(this.c, dwvhVar.b())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((((this.a ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "CardCarousel{cardWidth=" + this.a + ", jsonSource=" + this.b + ", cards=" + String.valueOf(this.c) + "}";
    }
}
