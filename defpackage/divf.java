/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public final class divf
implements divg {
    public final String a;
    public final dktq b;
    public final dktq c;
    public final String d;
    public final List e;
    public final dkts f;
    public final boolean g;
    public final fdae h;
    public final int i;
    private final boolean j;
    private final boolean k;

    public /* synthetic */ divf(String string, dktq dktq2, dktq dktq3, String string2, List list, dkts dkts2, int n, fdae fdae2, int n2) {
        if ((n2 & 0x10) != 0) {
            list = fcvo.a;
        }
        if ((n2 & 0x20) != 0) {
            dkts2 = null;
        }
        boolean bl = (n2 & 0x40) != 0;
        if ((n2 & 0x100) != 0) {
            n = 3;
        }
        if ((n2 & 8) != 0) {
            string2 = null;
        }
        if ((n2 & 4) != 0) {
            dktq3 = null;
        }
        this(string, dktq2, dktq3, string2, list, dkts2, bl, n, fdae2);
    }

    public divf(String string, dktq dktq2, dktq dktq3, String string2, List list, dkts dkts2, boolean bl, int n, fdae fdae2) {
        string.getClass();
        list.getClass();
        if (n != 0) {
            this.a = string;
            this.b = dktq2;
            this.c = dktq3;
            this.d = string2;
            this.e = list;
            this.f = dkts2;
            this.g = bl;
            this.j = false;
            this.i = n;
            this.k = true;
            this.h = fdae2;
            return;
        }
        throw null;
    }

    @Override
    public final divg a(fdae fdae2) {
        return new divf(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.i, fdae2);
    }

    @Override
    public final fdae b() {
        return this.h;
    }

    @Override
    public final boolean c() {
        return true;
    }

    public final boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof divf)) {
            return false;
        }
        object = (divf)object;
        if (!fdbq.f(this.a, ((divf)object).a)) {
            return false;
        }
        if (!fdbq.f(this.b, ((divf)object).b)) {
            return false;
        }
        if (!fdbq.f(this.c, ((divf)object).c)) {
            return false;
        }
        if (!fdbq.f(this.d, ((divf)object).d)) {
            return false;
        }
        if (!fdbq.f(this.e, ((divf)object).e)) {
            return false;
        }
        if (!fdbq.f(this.f, ((divf)object).f)) {
            return false;
        }
        if (this.g != ((divf)object).g) {
            return false;
        }
        boolean bl = ((divf)object).j;
        if (this.i != ((divf)object).i) {
            return false;
        }
        bl = ((divf)object).k;
        return fdbq.f(this.h, ((divf)object).h);
    }

    public final int hashCode() {
        int n = this.a.hashCode();
        int n2 = this.b.hashCode();
        Object object = this.c;
        int n3 = object == null ? 0 : ((dktq)object).hashCode();
        object = this.d;
        int n4 = object == null ? 0 : ((String)object).hashCode();
        int n5 = ((Object)this.e).hashCode();
        object = this.f;
        int n6 = object == null ? 0 : ((dktr)object).a;
        return (((((((((n * 31 + n2) * 31 + n3) * 31 + n4) * 31 + n5) * 31 + n6) * 31 + dive.a(this.g)) * 31 + dive.a(false)) * 31 + this.i) * 31 + dive.a(true)) * 31 + this.h.hashCode();
    }

    public final String toString() {
        StringBuilder stringBuilder = new StringBuilder("OptIn(title=");
        stringBuilder.append(this.a);
        stringBuilder.append(", confirmButton=");
        stringBuilder.append(this.b);
        stringBuilder.append(", denyButton=");
        stringBuilder.append(this.c);
        stringBuilder.append(", body=");
        stringBuilder.append(this.d);
        stringBuilder.append(", bodyAnnotations=");
        stringBuilder.append(this.e);
        stringBuilder.append(", illustration=");
        stringBuilder.append(this.f);
        stringBuilder.append(", showCloseButton=");
        stringBuilder.append(this.g);
        stringBuilder.append(", useEqualButtons=false, buttonLayout=");
        int n = this.i;
        String string = n != 1 ? (n != 2 ? "VERTICAL" : "HORIZONTAL_END") : "HORIZONTAL_EDGES";
        stringBuilder.append((Object)string);
        stringBuilder.append(", includeScrim=true, onDismiss=");
        stringBuilder.append(this.h);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
