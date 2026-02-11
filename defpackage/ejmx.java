package defpackage;

import j$.util.Optional;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ejmx extends ejnd {
    public final Optional a;
    public final List b;
    public final List c;
    private final euza d;
    private final Optional e;
    private final Optional f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ejmx(euza euzaVar, Optional optional, Optional optional2, Optional optional3, List list, List list2) {
        this.d = euzaVar;
        this.e = optional;
        this.a = optional2;
        this.f = optional3;
        this.b = list;
        this.c = list2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejnd
    public final euza a() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejnd
    public final Optional b() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejnd
    public final Optional c() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejnd
    public final Optional d() {
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejnd
    public final List e() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ejnd) {
            ejnd ejndVar = (ejnd) obj;
            if (this.d.equals(ejndVar.a()) && this.e.equals(ejndVar.b()) && this.a.equals(ejndVar.c()) && this.f.equals(ejndVar.d()) && ekjz.h(this.b, ejndVar.e()) && ekjz.h(this.c, ejndVar.f())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejnd
    public final List f() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((((((((((this.d.hashCode() ^ 1000003) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.a.hashCode()) * 1000003) ^ this.f.hashCode()) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        List list = this.c;
        List list2 = this.b;
        Optional optional = this.f;
        Optional optional2 = this.a;
        Optional optional3 = this.e;
        return "TextClassifierOptions{baseOptions=" + this.d.toString() + ", displayNamesLocale=" + optional3.toString() + ", maxResults=" + optional2.toString() + ", scoreThreshold=" + optional.toString() + ", categoryAllowlist=" + list2.toString() + ", categoryDenylist=" + list.toString() + "}";
    }
}
