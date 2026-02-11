/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;

public final class pil {
    public final String a;
    public final boolean b;
    public final List c;
    public List d;

    public pil(String arrayList, boolean bl, List arrayList2, List list) {
        arrayList2.getClass();
        list.getClass();
        this.a = arrayList;
        this.b = bl;
        this.c = arrayList2;
        this.d = list;
        arrayList = list;
        if (list.isEmpty()) {
            int n = arrayList2.size();
            arrayList2 = new ArrayList<String>(n);
            int n2 = 0;
            while (true) {
                arrayList = arrayList2;
                if (n2 >= n) break;
                arrayList2.add("ASC");
                ++n2;
            }
        }
        this.d = arrayList;
    }

    public final boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof pil)) {
            return false;
        }
        boolean bl = this.b;
        pil pil2 = (pil)object;
        if (bl != pil2.b) {
            return false;
        }
        if (!fdbq.f(this.c, pil2.c)) {
            return false;
        }
        if (!fdbq.f(this.d, pil2.d)) {
            return false;
        }
        object = this.a;
        if (fdgn.t((String)object, "index_")) {
            return fdgn.t(pil2.a, "index_");
        }
        return fdbq.f(object, pil2.a);
    }

    public final int hashCode() {
        String string = this.a;
        int n = fdgn.t(string, "index_") ? -1184239155 : string.hashCode();
        return ((n * 31 + this.b) * 31 + ((Object)this.c).hashCode()) * 31 + ((Object)this.d).hashCode();
    }

    public final String toString() {
        StringBuilder stringBuilder = new StringBuilder("\n            |Index {\n            |   name = '");
        stringBuilder.append(this.a);
        stringBuilder.append("',\n            |   unique = '");
        stringBuilder.append(this.b);
        stringBuilder.append("',\n            |   columns = {");
        pip.d(this.c);
        fctx fctx2 = fctx.a;
        stringBuilder.append(fctx2);
        stringBuilder.append("\n            |   orders = {");
        pip.c(this.d);
        stringBuilder.append(fctx2);
        stringBuilder.append("\n            |}\n        ");
        return fdgn.d(fdgn.e(stringBuilder.toString()));
    }
}
