package defpackage;

import defpackage.cssq;
import j$.util.Collection;
import j$.util.stream.Stream;
import java.util.regex.Matcher;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cssq {
    static final ejxr a;
    static final cssj b;
    static final cczv c;
    static final ejxr d;
    static final ejxr e;
    public static final /* synthetic */ int f = 0;
    private static final String g;
    private static final cssi h;
    private static final cssj i;
    private static final Object j;
    private static final ejxr k;

    /* compiled from: PG */
    public interface a {
        ains ab();

        void iH();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        String string = Character.toString((char) 0);
        g = string;
        cssh csshVar = (cssh) cssi.a.createBuilder();
        csshVar.copyOnWrite();
        cssi cssiVar = (cssi) csshVar.instance;
        cssiVar.b |= 1;
        cssiVar.c = "[\\u2000-\\u200A\\u1680\\u205F\\u3000]+([ \\t])";
        csshVar.copyOnWrite();
        cssi cssiVar2 = (cssi) csshVar.instance;
        cssiVar2.b |= 2;
        cssiVar2.d = "$1";
        csshVar.copyOnWrite();
        cssi.a((cssi) csshVar.instance);
        cssi cssiVar3 = (cssi) csshVar.build();
        h = cssiVar3;
        a = cdag.v("enable_replace_null_character");
        cssg cssgVar = (cssg) cssj.a.createBuilder();
        cssgVar.a(cssiVar3);
        cssj cssjVar = (cssj) cssgVar.build();
        i = cssjVar;
        cssg cssgVar2 = (cssg) cssj.a.createBuilder();
        cssgVar2.a(cssiVar3);
        cssh csshVar2 = (cssh) cssi.a.createBuilder();
        csshVar2.copyOnWrite();
        cssi cssiVar4 = (cssi) csshVar2.instance;
        string.getClass();
        cssiVar4.b |= 1;
        cssiVar4.c = string;
        csshVar2.copyOnWrite();
        cssi cssiVar5 = (cssi) csshVar2.instance;
        cssiVar5.b |= 2;
        cssiVar5.d = "";
        csshVar2.copyOnWrite();
        cssi.a((cssi) csshVar2.instance);
        cssgVar2.copyOnWrite();
        cssj cssjVar2 = (cssj) cssgVar2.instance;
        cssi cssiVar6 = (cssi) csshVar2.build();
        cssiVar6.getClass();
        cssjVar2.a();
        cssjVar2.b.add(cssiVar6);
        b = (cssj) cssgVar2.build();
        c = cdag.t(cdag.b, "text_sanitization_config", cssjVar, new dzze() { // from class: cssl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.dzze
            public final Object a(byte[] bArr) {
                return (cssj) evsn.parseFrom(cssj.a, bArr);
            }
        });
        j = new Object();
        d = ejxx.a(new ejxr() { // from class: cssm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                int i2 = cssq.f;
                ((cssq.a) cqtf.a(cssq.a.class)).iH();
                Stream map = Collection.EL.stream(((cssj) cssq.c.e()).b).map(new cssk());
                int i3 = ekgb.d;
                return (ekgb) map.collect(ekcv.a);
            }
        });
        e = ejxx.a(new ejxr() { // from class: cssn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                int i2 = cssq.f;
                ((cssq.a) cqtf.a(cssq.a.class)).iH();
                Stream map = Collection.EL.stream(cssq.b.b).map(new cssk());
                int i3 = ekgb.d;
                return (ekgb) map.collect(ekcv.a);
            }
        });
        k = ejxx.a(new ejxr() { // from class: csso
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                int i2 = cssq.f;
                return ((cssq.a) cqtf.a(cssq.a.class)).ab();
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002d A[Catch: all -> 0x008a, TryCatch #0 {, blocks: (B:6:0x0007, B:8:0x000f, B:10:0x0024, B:12:0x0035, B:13:0x003a, B:15:0x0040, B:16:0x004e, B:19:0x0056, B:20:0x005b, B:22:0x0065, B:23:0x0075, B:24:0x007b, B:11:0x002d), top: B:32:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a(String str) {
        boolean zC;
        ejxr ejxrVar = k;
        if (str == null) {
            return str;
        }
        synchronized (j) {
            ejxr ejxrVar2 = a;
            if (ejxrVar2.get() != null) {
                cczi ccziVar = (cczi) ejxrVar2.get();
                ccziVar.getClass();
                ekgb ekgbVar = ((Boolean) ccziVar.e()).booleanValue() ? (ekgb) e.get() : (ekgb) d.get();
                ekqh it = ekgbVar.iterator();
                zC = false;
                while (it.hasNext()) {
                    cssp csspVar = (cssp) it.next();
                    Matcher matcherB = csspVar.b();
                    matcherB.reset(str);
                    StringBuffer stringBuffer = null;
                    while (matcherB.find()) {
                        if (stringBuffer == null) {
                            stringBuffer = new StringBuffer();
                        }
                        matcherB.appendReplacement(stringBuffer, csspVar.a());
                    }
                    if (stringBuffer != null) {
                        zC = csspVar.c() | zC;
                        str = matcherB.appendTail(stringBuffer).toString();
                    }
                    matcherB.reset("");
                }
            }
        }
        if (zC) {
            ((ains) ejxrVar.get()).c("Bugle.Text.Sanitization.Success.Count");
        }
        return str;
    }
}
