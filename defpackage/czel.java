package defpackage;

import android.net.Uri;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class czel {
    static final cczv a = cdag.p(188246326);
    static final emps b;
    public static final /* synthetic */ int c = 0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        empr emprVar = (empr) emps.a.createBuilder();
        emrl emrlVar = (emrl) emrt.a.createBuilder();
        emrlVar.copyOnWrite();
        emrt emrtVar = (emrt) emrlVar.instance;
        emrtVar.i = 3;
        emrtVar.b |= 64;
        emrt emrtVar2 = (emrt) emrlVar.build();
        emprVar.copyOnWrite();
        emps empsVar = (emps) emprVar.instance;
        emrtVar2.getClass();
        empsVar.c = emrtVar2;
        empsVar.b |= 1;
        b = (emps) emprVar.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static long a(long j, int i) {
        return i * Math.round(j / i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(Uri uri, empq empqVar) {
        if (uri == null) {
            return;
        }
        String host = uri.getHost();
        if ("content".equals(uri.getScheme()) && host != null && host.startsWith("com.google.android.inputmethod.latin")) {
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments.size() == 3) {
                char c2 = 0;
                if ("content".equals(pathSegments.get(0))) {
                    String str = pathSegments.get(1);
                    switch (str.hashCode()) {
                        case -1890252483:
                            if (!str.equals("sticker")) {
                                c2 = 65535;
                                break;
                            }
                            break;
                        case -1448896059:
                            if (str.equals("tenor_gif")) {
                                c2 = 1;
                                break;
                            }
                            break;
                        case -102405906:
                            if (str.equals("bitmoji")) {
                                c2 = 4;
                                break;
                            }
                            break;
                        case 102340:
                            if (str.equals("gif")) {
                                c2 = 2;
                                break;
                            }
                            break;
                        case 583427413:
                            if (str.equals("make_a_gif")) {
                                c2 = 3;
                                break;
                            }
                            break;
                    }
                    if (c2 == 0) {
                        emqg emqgVar = emqg.a;
                        empqVar.copyOnWrite();
                        emqj emqjVar = (emqj) empqVar.instance;
                        emqj emqjVar2 = emqj.a;
                        emqgVar.getClass();
                        emqjVar.d = emqgVar;
                        emqjVar.c = 105;
                        return;
                    }
                    if (c2 == 1) {
                        empz empzVar = (empz) emqa.a.createBuilder();
                        empzVar.copyOnWrite();
                        emqa emqaVar = (emqa) empzVar.instance;
                        emqaVar.b = 1 | emqaVar.b;
                        emqaVar.c = "tenor.com";
                        empqVar.copyOnWrite();
                        emqj emqjVar3 = (emqj) empqVar.instance;
                        emqa emqaVar2 = (emqa) empzVar.build();
                        emqj emqjVar4 = emqj.a;
                        emqaVar2.getClass();
                        emqjVar3.d = emqaVar2;
                        emqjVar3.c = 104;
                        return;
                    }
                    if (c2 == 2) {
                        emqa emqaVar3 = emqa.a;
                        empqVar.copyOnWrite();
                        emqj emqjVar5 = (emqj) empqVar.instance;
                        emqj emqjVar6 = emqj.a;
                        emqaVar3.getClass();
                        emqjVar5.d = emqaVar3;
                        emqjVar5.c = 104;
                        return;
                    }
                    if (c2 != 3) {
                        if (c2 != 4) {
                            return;
                        }
                        empp emppVar = empp.a;
                        empqVar.copyOnWrite();
                        emqj emqjVar7 = (emqj) empqVar.instance;
                        emqj emqjVar8 = emqj.a;
                        emppVar.getClass();
                        emqjVar7.d = emppVar;
                        emqjVar7.c = 106;
                        return;
                    }
                    empz empzVar2 = (empz) emqa.a.createBuilder();
                    empzVar2.copyOnWrite();
                    emqa.a((emqa) empzVar2.instance);
                    empqVar.copyOnWrite();
                    emqj emqjVar9 = (emqj) empqVar.instance;
                    emqa emqaVar4 = (emqa) empzVar2.build();
                    emqj emqjVar10 = emqj.a;
                    emqaVar4.getClass();
                    emqjVar9.d = emqaVar4;
                    emqjVar9.c = 104;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void c(emoo emooVar, long j) {
        emoq emoqVar = (emoq) emor.a.createBuilder();
        emoqVar.copyOnWrite();
        emor emorVar = (emor) emoqVar.instance;
        emorVar.b |= 1;
        emorVar.c = (int) (j / 1000);
        emooVar.copyOnWrite();
        emop emopVar = (emop) emooVar.instance;
        emor emorVar2 = (emor) emoqVar.build();
        emop emopVar2 = emop.a;
        emorVar2.getClass();
        emopVar.f = emorVar2;
        emopVar.e = 207;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static void d(emoo emooVar, boolean z) {
        empl emplVar;
        if (z) {
            empj empjVar = (empj) empl.a.createBuilder();
            empjVar.copyOnWrite();
            empl emplVar2 = (empl) empjVar.instance;
            emplVar2.c = 1;
            emplVar2.b = 1 | emplVar2.b;
            emplVar = (empl) empjVar.build();
        } else {
            emplVar = empl.a;
        }
        emooVar.copyOnWrite();
        emop emopVar = (emop) emooVar.instance;
        emop emopVar2 = emop.a;
        emplVar.getClass();
        emopVar.d = emplVar;
        emopVar.c = 102;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void e(emoo emooVar) {
        empn empnVar = empn.a;
        emooVar.copyOnWrite();
        emop emopVar = (emop) emooVar.instance;
        emop emopVar2 = emop.a;
        empnVar.getClass();
        emopVar.f = empnVar;
        emopVar.e = 204;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void f(elha elhaVar) {
        throw new IllegalArgumentException("Invalid source, number representation: " + elhaVar.a());
    }
}
