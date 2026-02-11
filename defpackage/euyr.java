package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class euyr extends euza {
    public final Optional a;
    public final Optional b;
    public final Optional c;
    public final Optional d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public euyr(Optional optional, Optional optional2, Optional optional3, Optional optional4) {
        this.a = optional;
        this.b = optional2;
        this.c = optional3;
        this.d = optional4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.euza
    public final Optional a() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.euza
    public final Optional b() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.euza
    public final Optional c() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.euza
    public final Optional d() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof euza) {
            euza euzaVar = (euza) obj;
            if (this.a.equals(euzaVar.d()) && this.b.equals(euzaVar.c()) && this.c.equals(euzaVar.b())) {
                euzaVar.e();
                if (this.d.equals(euzaVar.a())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ 1) * 1000003) ^ this.d.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        Optional optional = this.c;
        Optional optional2 = this.b;
        return "BaseOptions{modelAssetPath=" + this.a.toString() + ", modelAssetFileDescriptor=" + String.valueOf(optional2) + ", modelAssetBuffer=" + String.valueOf(optional) + ", delegate=CPU, delegateOptions=" + String.valueOf(this.d) + "}";
    }

    @Override // defpackage.euza
    public final void e() {
    }
}
