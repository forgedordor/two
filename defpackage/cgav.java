package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class cgav extends cgdx {
    public final emgm a;
    public final Optional b;
    public final Optional c;
    public final Optional d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cgav(emgm emgmVar, Optional optional, Optional optional2, Optional optional3) {
        this.a = emgmVar;
        this.b = optional;
        this.c = optional2;
        this.d = optional3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgdx
    public final emgm a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgdx
    public final Optional b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgdx
    public final Optional c() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgdx
    public final Optional d() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cgdx) {
            cgdx cgdxVar = (cgdx) obj;
            if (this.a.equals(cgdxVar.a()) && this.b.equals(cgdxVar.b()) && this.c.equals(cgdxVar.d()) && this.d.equals(cgdxVar.c())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        Optional optional = this.d;
        Optional optional2 = this.c;
        Optional optional3 = this.b;
        return "ReportIssueNotificationData{issueType=" + this.a.toString() + ", message=" + String.valueOf(optional3) + ", throwable=" + String.valueOf(optional2) + ", psdMap=" + String.valueOf(optional) + "}";
    }
}
