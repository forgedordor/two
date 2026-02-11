/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class fgse
extends fgsy {
    static final String[] a = new String[]{"applet", "caption", "html", "marquee", "object", "table", "td", "th"};
    static final String[] b = new String[]{"ol", "ul"};
    static final String[] c = new String[]{"button"};
    static final String[] d = new String[]{"html", "table"};
    static final String[] e = new String[]{"optgroup", "option"};
    static final String[] f = new String[]{"dd", "dt", "li", "optgroup", "option", "p", "rb", "rp", "rt", "rtc"};
    static final String[] g = new String[]{"caption", "colgroup", "dd", "dt", "li", "optgroup", "option", "p", "rb", "rp", "rt", "rtc", "tbody", "td", "tfoot", "th", "thead", "tr"};
    static final String[] h = new String[]{"address", "applet", "area", "article", "aside", "base", "basefont", "bgsound", "blockquote", "body", "br", "button", "caption", "center", "col", "colgroup", "command", "dd", "details", "dir", "div", "dl", "dt", "embed", "fieldset", "figcaption", "figure", "footer", "form", "frame", "frameset", "h1", "h2", "h3", "h4", "h5", "h6", "head", "header", "hgroup", "hr", "html", "iframe", "img", "input", "isindex", "li", "link", "listing", "marquee", "menu", "meta", "nav", "noembed", "noframes", "noscript", "object", "ol", "p", "param", "plaintext", "pre", "script", "section", "select", "style", "summary", "table", "tbody", "td", "textarea", "tfoot", "th", "thead", "title", "tr", "ul", "wbr", "xmp"};
    private final String[] D = new String[]{null};
    public fgsg i;
    public fgsg j;
    public boolean k;
    public fgrs l;
    public fgrv m;
    public ArrayList n;
    public ArrayList o;
    public List p;
    public fgsr q;
    public boolean r;
    public boolean s;

    public static boolean M(ArrayList arrayList, fgrs fgrs2) {
        int n = arrayList.size();
        int n2 = n - 1;
        n = n2 >= 256 ? (n -= 257) : 0;
        while (n2 >= n) {
            if ((fgrs)arrayList.get(n2) == fgrs2) {
                return true;
            }
            --n2;
        }
        return false;
    }

    static final boolean S(fgrs fgrs2) {
        return fgre.g(((fgry)fgrs2).n(), h);
    }

    public static final void Y(ArrayList arrayList, fgrs fgrs2, fgrs fgrs3) {
        int n = arrayList.lastIndexOf(fgrs2);
        boolean bl = n != -1;
        fgqz.c(bl);
        arrayList.set(n, fgrs3);
    }

    private final void ae(String ... stringArray) {
        int n;
        int n2 = this.x.size();
        block0: while ((n = n2 - 1) >= 0) {
            fgrs fgrs2 = (fgrs)this.x.get(n);
            String string = ((fgry)fgrs2).n();
            String[] stringArray2 = fgre.a;
            int n3 = stringArray.length;
            for (n2 = 0; n2 < n3; ++n2) {
                if (stringArray[n2].equals(string)) break block0;
            }
            if (((fgry)fgrs2).n().equals("html")) break;
            this.x.remove(n);
            n2 = n;
        }
    }

    private final boolean af(String string, String[] stringArray, String[] stringArray2) {
        String[] stringArray3 = this.D;
        stringArray3[0] = string;
        return this.I(stringArray3, stringArray, stringArray2);
    }

    private final void ag(fgry fgry2) {
        if (this.x.isEmpty()) {
            this.w.K(fgry2);
        } else if (this.s && fgre.g(((fgry)this.Z()).n(), fgsf.A)) {
            this.t(fgry2);
        } else {
            this.Z().K(fgry2);
        }
        if (fgry2 instanceof fgrs) {
            fgrv fgrv2;
            fgry2 = (fgrs)fgry2;
            if (((fgrs)fgry2).e.i && (fgrv2 = this.m) != null) {
                fgrv2.a.add(fgry2);
            }
        }
    }

    final void A(fgrs fgrs2, int n) {
        this.h(fgrs2);
        try {
            this.n.add(n, fgrs2);
            return;
        }
        catch (IndexOutOfBoundsException indexOutOfBoundsException) {
            this.n.add(fgrs2);
            return;
        }
    }

    /*
     * Unable to fully structure code
     */
    final void B() {
        block7: {
            block6: {
                if (this.x.size() > 256) break block7;
                if (this.n.size() > 0) {
                    var5_1 = this.n;
                    var5_1 = (fgrs)var5_1.get(var5_1.size() - 1);
                } else {
                    var5_1 = null;
                }
                if (var5_1 == null || this.L((fgrs)var5_1)) break block7;
                var3_2 = this.n.size();
                var2_4 = var1_3 = var3_2 - 12;
                if (var1_3 < 0) {
                    var2_4 = 0;
                }
                var1_3 = var4_5 = var3_2 - 1;
                do {
                    block8: {
                        if (var1_3 != var2_4) break block8;
                        var3_2 = 1;
                        ** GOTO lbl32
                    }
                    var5_1 = this.n;
                    var3_2 = var1_3 - 1;
                    var6_6 = (fgrs)var5_1.get(var3_2);
                    var5_1 = var6_6;
                    var1_3 = var3_2;
                    if (var6_6 == null) break block6;
                    var5_1 = var6_6;
                    var1_3 = var3_2;
                } while (!this.L(var6_6));
                var1_3 = var3_2;
                var5_1 = var6_6;
            }
            while (true) {
                var3_2 = 0;
lbl32:
                // 2 sources

                var2_4 = var1_3;
                if (var3_2 == 0) {
                    var5_1 = this.n;
                    var2_4 = var1_3 + 1;
                    var5_1 = (fgrs)var5_1.get(var2_4);
                }
                fgqz.g(var5_1);
                var6_6 = new fgrs(this.aa(var5_1.n(), this.A), null, var5_1.v().g());
                this.q(var6_6);
                this.n.set(var2_4, var6_6);
                if (var2_4 == var4_5) break;
                var1_3 = var2_4;
            }
        }
    }

    final void C(fgrs fgrs2) {
        int n;
        int n2 = this.n.size();
        while ((n = n2 - 1) >= 0) {
            n2 = n;
            if ((fgrs)this.n.get(n) != fgrs2) continue;
            this.n.remove(n);
            break;
        }
    }

    final void D() {
        if (!this.K("body")) {
            fgrs fgrs2;
            ArrayList arrayList;
            block3: {
                arrayList = this.x;
                fgrs fgrs3 = this.w.j();
                Iterator iterator = fgrs3.t().iterator();
                while (iterator.hasNext()) {
                    fgrs fgrs4;
                    fgrs2 = fgrs4 = (fgrs)iterator.next();
                    if (!"body".equals(((fgry)fgrs4).n())) {
                        if (!"frameset".equals(((fgry)fgrs4).n())) continue;
                        fgrs2 = fgrs4;
                    }
                    break block3;
                }
                fgrs2 = fgrs3.w("body");
            }
            arrayList.add(fgrs2);
        }
        this.i = fgsg.g;
    }

    final boolean E(String string) {
        return this.G(string, c);
    }

    final boolean F(String string) {
        return this.G(string, null);
    }

    final boolean G(String string, String[] stringArray) {
        return this.af(string, a, stringArray);
    }

    final boolean H(String string) {
        int n = this.x.size();
        while (--n >= 0) {
            String string2 = ((fgry)((fgrs)this.x.get(n))).n();
            if (string2.equals(string)) {
                return true;
            }
            if (fgre.g(string2, e)) continue;
            return false;
        }
        fgqz.a("Should not be reachable");
        return false;
    }

    public final boolean I(String[] stringArray, String[] stringArray2, String[] stringArray3) {
        int n = this.x.size();
        int n2 = n - 1;
        n = n2 > 100 ? (n -= 101) : 0;
        while (n2 >= n) {
            String string = ((fgry)((fgrs)this.x.get(n2))).n();
            if (fgre.g(string, stringArray)) {
                return true;
            }
            if (fgre.g(string, stringArray2)) {
                return false;
            }
            if (stringArray3 != null && fgre.g(string, stringArray3)) {
                return false;
            }
            --n2;
        }
        return false;
    }

    final boolean J(String string) {
        return this.af(string, d, null);
    }

    final boolean K(String string) {
        return this.e(string) != null;
    }

    final boolean L(fgrs fgrs2) {
        return fgse.M(this.x, fgrs2);
    }

    @Override
    public final boolean N(fgsu fgsu2) {
        this.z = fgsu2;
        return this.i.a(fgsu2, this);
    }

    final boolean O(fgsu fgsu2, fgsg fgsg2) {
        this.z = fgsu2;
        return fgsg2.a(fgsu2, this);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    final boolean P() {
        var1_1 = this.x.size();
        var3_2 = var1_1 - 1;
        var2_3 = var3_2 >= 256 ? var1_1 - 257 : 0;
        var6_4 = this.i;
        if (this.x.size() == 0) {
            this.i = fgsg.g;
        }
        var4_5 = false;
        block31: while (var3_2 >= var2_3) {
            block39: {
                block40: {
                    block38: {
                        var5_6 /* !! */  = (fgrs)this.x.get(var3_2);
                        if (var3_2 == var2_3) {
                            var4_5 = true;
                        }
                        var5_6 /* !! */  = var5_6 /* !! */  != null ? var5_6 /* !! */ .n() : "";
                        switch (var5_6 /* !! */ .hashCode()) {
                            default: {
                                break;
                            }
                            case 552573414: {
                                if (!var5_6 /* !! */ .equals("caption")) break;
                                var1_1 = 7;
                                break block38;
                            }
                            case 110326868: {
                                if (!var5_6 /* !! */ .equals("thead")) break;
                                var1_1 = 5;
                                break block38;
                            }
                            case 110277346: {
                                if (!var5_6 /* !! */ .equals("tfoot")) break;
                                var1_1 = 6;
                                break block38;
                            }
                            case 110157846: {
                                if (!var5_6 /* !! */ .equals("tbody")) break;
                                var1_1 = 4;
                                break block38;
                            }
                            case 110115790: {
                                if (!var5_6 /* !! */ .equals("table")) break;
                                var1_1 = 9;
                                break block38;
                            }
                            case 3213227: {
                                if (!var5_6 /* !! */ .equals("html")) break;
                                var1_1 = 14;
                                break block38;
                            }
                            case 3198432: {
                                if (!var5_6 /* !! */ .equals("head")) break;
                                var1_1 = 11;
                                break block38;
                            }
                            case 3029410: {
                                if (!var5_6 /* !! */ .equals("body")) break;
                                var1_1 = 12;
                                break block38;
                            }
                            case 3710: {
                                if (!var5_6 /* !! */ .equals("tr")) break;
                                var1_1 = 3;
                                break block38;
                            }
                            case 3700: {
                                if (!var5_6 /* !! */ .equals("th")) break;
                                var1_1 = 2;
                                break block38;
                            }
                            case 3696: {
                                if (!var5_6 /* !! */ .equals("td")) break;
                                var1_1 = 1;
                                break block38;
                            }
                            case -636197633: {
                                if (!var5_6 /* !! */ .equals("colgroup")) break;
                                var1_1 = 8;
                                break block38;
                            }
                            case -906021636: {
                                if (!var5_6 /* !! */ .equals("select")) break;
                                var1_1 = 0;
                                break block38;
                            }
                            case -1321546630: {
                                if (!var5_6 /* !! */ .equals("template")) break;
                                var1_1 = 10;
                                break block38;
                            }
                            case -1644953643: {
                                if (!var5_6 /* !! */ .equals("frameset")) break;
                                var1_1 = 13;
                                break block38;
                            }
                        }
                        var1_1 = -1;
                    }
                    switch (var1_1) {
                        default: {
                            if (!var4_5) break block39;
                            ** GOTO lbl88
                        }
                        case 14: {
                            var5_6 /* !! */  = this.l == null ? fgsg.c : fgsg.f;
                            ** GOTO lbl90
                        }
                        case 13: {
                            var5_6 /* !! */  = fgsg.t;
                            ** GOTO lbl90
                        }
lbl88:
                        // 4 sources

                        case 12: {
                            var5_6 /* !! */  = fgsg.g;
lbl90:
                            // 4 sources

                            while (true) {
                                this.i = var5_6 /* !! */ ;
                                break block31;
                                break;
                            }
                        }
                        case 11: {
                            if (var4_5) ** GOTO lbl88
                            var5_6 /* !! */  = fgsg.d;
                            ** continue;
                        }
                        case 10: {
                            if (this.o.size() > 0) {
                                var5_6 /* !! */  = this.o;
                                var5_6 /* !! */  = (fgsg)var5_6 /* !! */ .get(var5_6 /* !! */ .size() - 1);
                            } else {
                                var5_6 /* !! */  = null;
                            }
                            fgqz.h(var5_6 /* !! */ , "Bug: no template insertion mode on stack!");
                            break block40;
                        }
                        case 9: {
                            var5_6 /* !! */  = fgsg.i;
                            break block40;
                        }
                        case 8: {
                            var5_6 /* !! */  = fgsg.l;
                            break block40;
                        }
                        case 7: {
                            var5_6 /* !! */  = fgsg.k;
                            break block40;
                        }
                        case 4: 
                        case 5: 
                        case 6: {
                            var5_6 /* !! */  = fgsg.m;
                            break block40;
                        }
                        case 3: {
                            var5_6 /* !! */  = fgsg.n;
                            break block40;
                        }
                        case 1: 
                        case 2: {
                            if (var4_5) ** GOTO lbl88
                            var5_6 /* !! */  = fgsg.o;
                            break block40;
                        }
                        case 0: 
                    }
                    var5_6 /* !! */  = fgsg.p;
                }
                this.i = var5_6 /* !! */ ;
                break;
            }
            --var3_2;
        }
        return this.i != var6_4;
    }

    final void Q() {
        this.o("p");
        if (!"p".equals(((fgry)this.Z()).n())) {
            this.m(this.i);
        }
        this.V("p");
    }

    final void R(fgss object, boolean bl, boolean bl2) {
        fgsl fgsl2 = this.aa(((fgst)object).d(), this.A);
        fgsj fgsj2 = this.A;
        object = ((fgss)object).g;
        fgsj2.c((fgrh)object);
        object = new fgrv(fgsl2, (fgrh)object);
        if (bl2) {
            if (!this.K("template")) {
                this.m = object;
            }
        } else {
            this.m = object;
        }
        this.ag((fgry)object);
        if (bl) {
            this.x.add(object);
        }
    }

    final void T() {
        int n = this.x.size();
        fgrs fgrs2 = (fgrs)this.x.remove(n - 1);
    }

    final void U() {
        int n = this.x.size();
        while (--n >= 0 && !((fgry)((fgrs)this.x.get(n))).n().equals("ruby")) {
            this.x.remove(n);
        }
    }

    final void V(String string) {
        int n = this.x.size();
        while (--n >= 0) {
            fgrs fgrs2 = (fgrs)this.x.get(n);
            this.x.remove(n);
            if (!((fgry)fgrs2).n().equals(string)) continue;
        }
    }

    final void W() {
        if (this.o.size() > 0) {
            Object object = this.o;
            object = (fgsg)((Object)object.remove(object.size() - 1));
        }
    }

    final void X(fgrs fgrs2) {
        int n;
        int n2 = this.x.size();
        while ((n = n2 - 1) >= 0) {
            n2 = n;
            if ((fgrs)this.x.get(n) != fgrs2) continue;
            this.x.remove(n);
            break;
        }
    }

    final int a(fgrs fgrs2) {
        for (int i = 0; i < this.n.size(); ++i) {
            if (fgrs2 != this.n.get(i)) continue;
            return i;
        }
        return -1;
    }

    final int b() {
        return this.o.size();
    }

    final fgrs c(fgrs fgrs2) {
        int n = this.x.size() - 1;
        while (n >= 0) {
            int n2 = n - 1;
            if ((fgrs)this.x.get(n) != fgrs2) {
                n = n2;
                continue;
            }
            return (fgrs)this.x.get(n2);
        }
        return null;
    }

    final fgrs d(String string) {
        fgrs fgrs2;
        int n = this.n.size();
        while (--n >= 0 && (fgrs2 = (fgrs)this.n.get(n)) != null) {
            if (!((fgry)fgrs2).n().equals(string)) continue;
            return fgrs2;
        }
        return null;
    }

    final fgrs e(String string) {
        int n = this.x.size();
        int n2 = n - 1;
        n = n2 >= 256 ? (n -= 257) : 0;
        while (n2 >= n) {
            fgrs fgrs2 = (fgrs)this.x.get(n2);
            if (((fgry)fgrs2).n().equals(string)) {
                return fgrs2;
            }
            --n2;
        }
        return null;
    }

    final fgrs f(fgss object) {
        Object object2;
        Object object3;
        block8: {
            if (!((fgst)object).p() || ((fgss)object).g.n()) break block8;
            object3 = ((fgss)object).g;
            object2 = this.A;
            if (((fgrh)object3).n()) break block8;
            boolean bl = ((fgsj)object2).d;
            int n = 0;
            int n2 = 0;
            while (n < ((fgrh)object3).b.length) {
                String[] stringArray;
                int n3;
                int n4 = n3 = n + 1;
                while (n4 < (stringArray = ((fgrh)object3).b).length && (object2 = stringArray[n4]) != null) {
                    int n5;
                    int n6;
                    block10: {
                        block11: {
                            block9: {
                                if (!bl) break block9;
                                n6 = n2;
                                n5 = n4;
                                if (!stringArray[n].equals(object2)) break block10;
                                break block11;
                            }
                            n6 = n2;
                            n5 = n4;
                            if (!stringArray[n].equalsIgnoreCase((String)object2)) break block10;
                        }
                        n6 = n2 + 1;
                        ((fgrh)object3).k(n4);
                        n5 = n4 - 1;
                    }
                    n4 = n5 + 1;
                    n2 = n6;
                }
                n = n3;
            }
            if (n2 > 0) {
                object3 = ((fgss)object).b;
                object2 = this.t.b;
                if (((fgsi)object2).a()) {
                    ((ArrayList)object2).add(new fgsh(this.u, "Dropped duplicate attribute(s) in tag [%s]", object3));
                }
            }
        }
        if (((fgst)object).f) {
            object = this.g((fgss)object);
            this.x.add(object);
            this.v.q(fgsx.a);
            object2 = this.v;
            object3 = this.q;
            ((fgst)object3).c();
            ((fgst)object3).q(((fgrs)object).p());
            ((fgsw)object2).j((fgsu)object3);
            return object;
        }
        object2 = this.aa(((fgst)object).d(), this.A);
        object3 = this.A;
        object = ((fgss)object).g;
        ((fgsj)object3).c((fgrh)object);
        object = new fgrs((fgsl)object2, null, (fgrh)object);
        this.ag((fgry)object);
        this.x.add(object);
        return object;
    }

    final fgrs g(fgss fgss2) {
        fgsl fgsl2 = this.aa(fgss2.d(), this.A);
        Object object = this.A;
        fgrh fgrh2 = fgss2.g;
        ((fgsj)object).c(fgrh2);
        object = new fgrs(fgsl2, null, fgrh2);
        this.ag((fgry)object);
        if (fgss2.f) {
            if (fgsl.a.containsKey(fgsl2.b)) {
                if (!fgsl2.f) {
                    this.v.p("Tag [%s] cannot be self closing; not a void tag", fgsl2.c);
                    return object;
                }
            } else {
                fgsl2.g = true;
            }
        }
        return object;
    }

    final void h(fgrs fgrs2) {
        int n = this.n.size();
        int n2 = n - 1;
        int n3 = 0;
        while (true) {
            fgrs fgrs3;
            int n4;
            int n5 = n4 = n - 13;
            if (n4 < 0) {
                n5 = 0;
            }
            if (n2 < n5 || (fgrs3 = (fgrs)this.n.get(n2)) == null) break;
            n5 = n3;
            if (((fgry)fgrs2).n().equals(((fgry)fgrs3).n())) {
                n5 = n3;
                if (fgrs2.v().equals(fgrs3.v())) {
                    n5 = n3 + 1;
                }
            }
            if (n5 == 3) {
                this.n.remove(n2);
                return;
            }
            --n2;
            n3 = n5;
        }
    }

    final void i() {
        int n;
        fgrs fgrs2;
        while (!this.n.isEmpty() && (fgrs2 = (n = this.n.size()) > 0 ? (fgrs)this.n.remove(n - 1) : null) != null) {
        }
    }

    final void j() {
        this.ae("tbody", "tfoot", "thead", "template");
    }

    final void k() {
        this.ae("table", "template");
    }

    final void l() {
        this.ae("tr", "template");
    }

    final void m(fgsg fgsg2) {
        if (this.t.b.a()) {
            this.t.b.add(new fgsh(this.u, "Unexpected %s token [%s] when in state [%s]", new Object[]{this.z.getClass().getSimpleName(), this.z, fgsg2}));
        }
    }

    final void n() {
        this.p(false);
    }

    final void o(String string) {
        while (fgre.g(((fgry)this.Z()).n(), f) && (string == null || !this.ab(string))) {
            this.T();
        }
    }

    final void p(boolean bl) {
        String[] stringArray = bl ? g : f;
        while (fgre.g(((fgry)this.Z()).n(), stringArray)) {
            this.T();
        }
    }

    final void q(fgrs fgrs2) {
        this.ag(fgrs2);
        this.x.add(fgrs2);
    }

    final void r(fgsn object) {
        fgrs fgrs2 = this.Z();
        String string = ((fgry)fgrs2).n();
        boolean bl = object instanceof fgsm;
        object = ((fgsn)object).a;
        object = bl ? new fgri((String)object) : (!string.equals("script") && !string.equals("style") ? new fgsb((String)object) : new fgrk((String)object));
        fgrs2.K((fgry)object);
    }

    final void s(fgso fgso2) {
        this.ag(new fgrj(fgso2.b()));
    }

    final void t(fgry fgry2) {
        boolean bl;
        fgrs fgrs2;
        fgrs fgrs3;
        block3: {
            block4: {
                block1: {
                    block2: {
                        fgrs3 = this.e("table");
                        if (fgrs3 == null) break block1;
                        if (fgrs3.x() == null) break block2;
                        fgrs2 = fgrs3.x();
                        bl = true;
                        break block3;
                    }
                    fgrs2 = this.c(fgrs3);
                    break block4;
                }
                fgrs2 = (fgrs)this.x.get(0);
            }
            bl = false;
        }
        if (bl) {
            fgqz.g(fgrs3);
            fgqz.g(fgrs3.k);
            fgrs3.k.R(fgrs3.l, fgry2);
            return;
        }
        fgrs2.K(fgry2);
    }

    public final String toString() {
        String string = String.valueOf(this.z);
        String string2 = String.valueOf((Object)this.i);
        String string3 = String.valueOf(this.Z());
        StringBuilder stringBuilder = new StringBuilder("TreeBuilder{currentToken=");
        stringBuilder.append(string);
        stringBuilder.append(", state=");
        stringBuilder.append(string2);
        stringBuilder.append(", currentElement=");
        stringBuilder.append(string3);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    final void u() {
        this.n.add(null);
    }

    final void v() {
        this.j = this.i;
    }

    final void w() {
        this.p = new ArrayList();
    }

    final void x(String ... stringArray) {
        int n = this.x.size();
        while (--n >= 0) {
            fgrs fgrs2 = (fgrs)this.x.get(n);
            this.x.remove(n);
            if (!fgre.g(((fgry)fgrs2).n(), stringArray)) continue;
        }
    }

    final void y(fgrs fgrs2) {
        this.h(fgrs2);
        this.n.add(fgrs2);
    }

    final void z(fgsg fgsg2) {
        this.o.add(fgsg2);
    }
}
