/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public final class djmn
implements djmy {
    public final String a;
    public final List b;
    public final djrr c;
    public final String d;
    public final List e;
    public final djvp f;
    public final dktq g;
    public final dktq h;
    public final fdae i;

    public djmn(String string, List list, djrr djrr2, String string2, List list2, djvp djvp2, dktq dktq2, dktq dktq3, fdae fdae2) {
        list.getClass();
        list2.getClass();
        fdae2.getClass();
        this.a = string;
        this.b = list;
        this.c = djrr2;
        this.d = string2;
        this.e = list2;
        this.f = djvp2;
        this.g = dktq2;
        this.h = dktq3;
        this.i = fdae2;
    }

    public /* synthetic */ djmn(String string, List list, djrr djrr2, String string2, List list2, djvp djvp2, dktq dktq2, dktq dktq3, fdae fdae2, int n) {
        if ((n & 0x10) != 0) {
            list2 = fcvo.a;
        }
        if ((n & 0x20) != 0) {
            djvp2 = null;
        }
        if ((n & 0x40) != 0) {
            dktq2 = null;
        }
        if ((n & 0x80) != 0) {
            dktq3 = null;
        }
        if ((n & 0x100) != 0) {
            fdae2 = new djmm();
        }
        if ((n & 8) != 0) {
            string2 = null;
        }
        if ((n & 4) != 0) {
            djrr2 = null;
        }
        this(string, list, djrr2, string2, list2, djvp2, dktq2, dktq3, fdae2);
    }

    public static /* synthetic */ djmn b(djmn object, String string, List list, String string2, dktq dktq2, dktq dktq3, fdae fdae2, int n) {
        if ((n & 1) != 0) {
            string = ((djmn)object).a;
        }
        if ((n & 2) != 0) {
            list = ((djmn)object).b;
        }
        djvp djvp2 = null;
        djrr djrr2 = (n & 4) != 0 ? ((djmn)object).c : null;
        if ((n & 8) != 0) {
            string2 = ((djmn)object).d;
        }
        List list2 = (n & 0x10) != 0 ? ((djmn)object).e : null;
        if ((n & 0x20) != 0) {
            djvp2 = ((djmn)object).f;
        }
        if ((n & 0x40) != 0) {
            dktq2 = ((djmn)object).g;
        }
        if ((n & 0x80) != 0) {
            dktq3 = ((djmn)object).h;
        }
        object = (n & 0x100) != 0 ? ((djmn)object).i : fdae2;
        string.getClass();
        list.getClass();
        list2.getClass();
        object.getClass();
        return new djmn(string, list, djrr2, string2, list2, djvp2, dktq2, dktq3, (fdae)object);
    }

    @Override
    public final /* synthetic */ djmy a(boolean bl, fdae fdae2) {
        return djmg.a(this, bl, fdae2);
    }

    public final boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof djmn)) {
            return false;
        }
        object = (djmn)object;
        if (!fdbq.f(this.a, ((djmn)object).a)) {
            return false;
        }
        if (!fdbq.f(this.b, ((djmn)object).b)) {
            return false;
        }
        if (this.c != ((djmn)object).c) {
            return false;
        }
        if (!fdbq.f(this.d, ((djmn)object).d)) {
            return false;
        }
        if (!fdbq.f(this.e, ((djmn)object).e)) {
            return false;
        }
        if (!fdbq.f(this.f, ((djmn)object).f)) {
            return false;
        }
        if (!fdbq.f(this.g, ((djmn)object).g)) {
            return false;
        }
        if (!fdbq.f(this.h, ((djmn)object).h)) {
            return false;
        }
        return fdbq.f(this.i, ((djmn)object).i);
    }

    public final int hashCode() {
        int n = this.a.hashCode();
        int n2 = ((Object)this.b).hashCode();
        Object object = this.c;
        int n3 = 0;
        int n4 = object == null ? 0 : ((Enum)object).hashCode();
        object = this.d;
        int n5 = object == null ? 0 : ((String)object).hashCode();
        int n6 = ((Object)this.e).hashCode();
        object = this.f;
        int n7 = object == null ? 0 : object.hashCode();
        object = this.g;
        int n8 = object == null ? 0 : ((dktq)object).hashCode();
        object = this.h;
        if (object != null) {
            n3 = ((dktq)object).hashCode();
        }
        return (((((((n * 31 + n2) * 31 + n4) * 31 + n5) * 31 + n6) * 31 + n7) * 31 + n8) * 31 + n3) * 31 + this.i.hashCode();
    }

    public final String toString() {
        StringBuilder stringBuilder = new StringBuilder("Option(title=");
        stringBuilder.append(this.a);
        stringBuilder.append(", items=");
        stringBuilder.append(this.b);
        stringBuilder.append(", icon=");
        stringBuilder.append((Object)this.c);
        stringBuilder.append(", body=");
        stringBuilder.append(this.d);
        stringBuilder.append(", bodyAnnotations=");
        stringBuilder.append(this.e);
        stringBuilder.append(", footerItem=");
        stringBuilder.append(this.f);
        stringBuilder.append(", confirmButton=");
        stringBuilder.append(this.g);
        stringBuilder.append(", dismissButton=");
        stringBuilder.append(this.h);
        stringBuilder.append(", onDismissRequest=");
        stringBuilder.append(this.i);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
