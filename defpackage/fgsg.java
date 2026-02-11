package defpackage;

import androidx.car.app.navigation.model.Maneuver;
import com.google.android.ims.rcsservice.businessinfo.BusinessInfoDatabaseConstants;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import com.google.android.ims.rcsservice.chatsession.message.groupmanagement.GroupManagementRequest;
import java.io.IOException;
import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes6.dex */
public enum fgsg {
    Initial,
    BeforeHtml,
    BeforeHead,
    InHead,
    InHeadNoscript,
    AfterHead,
    InBody,
    Text,
    InTable,
    InTableText,
    InCaption,
    InColumnGroup,
    InTableBody,
    InRow,
    InCell,
    InSelect,
    InSelectInTable,
    InTemplate,
    AfterBody,
    InFrameset,
    AfterFrameset,
    AfterAfterBody,
    AfterAfterFrameset,
    ForeignContent;

    private static final String y = "\u0000";

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean A(fgsu fgsuVar, fgse fgseVar) {
        return fgseVar.O(fgsuVar, InTable);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean B(fgsu fgsuVar, fgsy fgsyVar) {
        if (fgsyVar.ac("tr")) {
            return fgsyVar.N(fgsuVar);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean C(fgsu fgsuVar, fgse fgseVar) {
        return fgseVar.O(fgsuVar, InBody);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void D(fgse fgseVar) {
        if (fgseVar.J("td")) {
            fgseVar.ac("td");
        } else {
            fgseVar.ac("th");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean E(fgsu fgsuVar, fgse fgseVar) {
        fgseVar.q(new fgrs(fgseVar.aa("html", fgseVar.A), null));
        fgseVar.i = BeforeHead;
        return fgseVar.N(fgsuVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean F(fgsu fgsuVar, fgsy fgsyVar) {
        fgsyVar.ac("head");
        return fgsyVar.N(fgsuVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void G(fgsu fgsuVar, fgse fgseVar) {
        fgseVar.m(this);
        fgsn fgsnVar = new fgsn();
        fgsnVar.a = fgsuVar.toString();
        fgseVar.r(fgsnVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void H(fgsu fgsuVar, fgse fgseVar) {
        fgseVar.ad("body");
        fgseVar.r = true;
        fgseVar.N(fgsuVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static final boolean t(fgsu fgsuVar, fgse fgseVar) {
        if (w(fgsuVar)) {
            return true;
        }
        if (fgsuVar.t()) {
            fgseVar.s((fgso) fgsuVar);
            return true;
        }
        if (!fgsuVar.u()) {
            fgseVar.i = BeforeHtml;
            return fgseVar.N(fgsuVar);
        }
        fgsp fgspVar = (fgsp) fgsuVar;
        fgrn fgrnVar = new fgrn(fgseVar.A.b(fgspVar.b()), fgspVar.c.toString(), fgspVar.d.toString());
        fgrnVar.h(fgspVar.b);
        fgseVar.w.K(fgrnVar);
        if (fgspVar.e) {
            fgseVar.w.d = 2;
        }
        fgseVar.i = BeforeHtml;
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void v(fgss fgssVar, fgse fgseVar) {
        fgseVar.v.q(fgsx.Rawtext);
        fgseVar.v();
        fgseVar.i = Text;
        fgseVar.f(fgssVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean w(fgsu fgsuVar) {
        if (fgsuVar.s()) {
            return fgre.h(((fgsn) fgsuVar).a);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean x(fgsu fgsuVar, fgse fgseVar) {
        if (!fgseVar.ab("colgroup")) {
            fgseVar.m(this);
            return false;
        }
        fgseVar.T();
        fgseVar.i = InTable;
        fgseVar.N(fgsuVar);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean y(fgsu fgsuVar, fgse fgseVar) {
        if (!fgseVar.J("tbody") && !fgseVar.J("thead") && !fgseVar.F("tfoot")) {
            fgseVar.m(this);
            return false;
        }
        fgseVar.j();
        fgseVar.ac(fgseVar.Z().n());
        return fgseVar.N(fgsuVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean z(fgsu fgsuVar, fgse fgseVar) {
        return fgseVar.O(fgsuVar, InTable);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x02c4, code lost:
    
        switch(r19) {
            case 3273: goto L224;
            case 3274: goto L221;
            case 3275: goto L218;
            case 3276: goto L215;
            case 3277: goto L212;
            case 3278: goto L209;
            default: goto L260;
        };
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x059f  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x05a2  */
    /* JADX WARN: Removed duplicated region for block: B:601:0x089a  */
    /* JADX WARN: Removed duplicated region for block: B:954:0x04e2 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16, types: [int] */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r24v0, types: [fgse, fgsy] */
    /* JADX WARN: Type inference failed for: r4v49, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final boolean a(fgsu fgsuVar, fgse fgseVar) throws IOException {
        char c;
        fgrs fgrsVarE;
        fgrv fgrvVar;
        fgsr fgsrVar;
        String str;
        fgrs fgrsVar;
        boolean z2;
        boolean z3 = true;
        switch (this) {
            case Initial:
                return t(fgsuVar, fgseVar);
            case BeforeHtml:
                return b(fgsuVar, fgseVar);
            case BeforeHead:
                return c(fgsuVar, fgseVar);
            case InHead:
                return d(fgsuVar, fgseVar);
            case InHeadNoscript:
                return e(fgsuVar, fgseVar);
            case AfterHead:
                if (w(fgsuVar)) {
                    fgseVar.r((fgsn) fgsuVar);
                    return true;
                }
                if (fgsuVar.t()) {
                    fgseVar.s((fgso) fgsuVar);
                    return true;
                }
                if (fgsuVar.u()) {
                    fgseVar.m(this);
                    return true;
                }
                if (!fgsuVar.x()) {
                    if (!fgsuVar.w()) {
                        H(fgsuVar, fgseVar);
                        return true;
                    }
                    String str2 = ((fgsr) fgsuVar).b;
                    if (fgre.g(str2, fgsf.d)) {
                        H(fgsuVar, fgseVar);
                        return true;
                    }
                    if (str2.equals("template")) {
                        fgseVar.O(fgsuVar, InHead);
                        return true;
                    }
                    fgseVar.m(this);
                    return false;
                }
                fgss fgssVar = (fgss) fgsuVar;
                String str3 = fgssVar.b;
                if (str3.equals("html")) {
                    return fgseVar.O(fgsuVar, InBody);
                }
                if (str3.equals("body")) {
                    fgseVar.f(fgssVar);
                    fgseVar.r = false;
                    fgseVar.i = InBody;
                    return true;
                }
                if (str3.equals("frameset")) {
                    fgseVar.f(fgssVar);
                    fgseVar.i = InFrameset;
                    return true;
                }
                if (!fgre.g(str3, fgsf.g)) {
                    if (str3.equals("head")) {
                        fgseVar.m(this);
                        return false;
                    }
                    H(fgsuVar, fgseVar);
                    return true;
                }
                fgseVar.m(this);
                fgrs fgrsVar2 = fgseVar.l;
                fgseVar.x.add(fgrsVar2);
                fgseVar.O(fgsuVar, InHead);
                fgseVar.X(fgrsVar2);
                return true;
            case InBody:
                int i = fgsuVar.h;
                int i2 = i - 1;
                if (i == 0) {
                    throw null;
                }
                if (i2 == 0) {
                    fgseVar.m(this);
                    return false;
                }
                int i3 = 3;
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            fgseVar.s((fgso) fgsuVar);
                            return true;
                        }
                        if (i2 != 4) {
                            if (i2 == 5 && fgseVar.b() > 0) {
                                return fgseVar.O(fgsuVar, InTemplate);
                            }
                            return true;
                        }
                        fgsn fgsnVar = (fgsn) fgsuVar;
                        if (fgsnVar.a.equals(y)) {
                            fgseVar.m(this);
                            return false;
                        }
                        if (fgseVar.r && w(fgsnVar)) {
                            fgseVar.B();
                            fgseVar.r(fgsnVar);
                            return true;
                        }
                        fgseVar.B();
                        fgseVar.r(fgsnVar);
                        fgseVar.r = false;
                        return true;
                    }
                    fgsrVar = (fgsr) fgsuVar;
                    str = fgsrVar.b;
                    int iHashCode = str.hashCode();
                    switch (str) {
                        case "template":
                            fgseVar.O(fgsuVar, InHead);
                            return true;
                        case "sarcasm":
                        case "span":
                            return f(fgsuVar, fgseVar);
                        case "li":
                            if (!fgseVar.G(str, fgse.b)) {
                                fgseVar.m(this);
                                return false;
                            }
                            fgseVar.o(str);
                            if (!fgseVar.ab(str)) {
                                fgseVar.m(this);
                            }
                            fgseVar.V(str);
                            return true;
                        case "body":
                            if (!fgseVar.F("body")) {
                                fgseVar.m(this);
                                return false;
                            }
                            f(fgsuVar, fgseVar);
                            fgseVar.i = AfterBody;
                            return true;
                        case "html":
                            if (fgseVar.ac("body")) {
                                return fgseVar.N(fgsrVar);
                            }
                            return true;
                        case "form":
                            if (fgseVar.K("template")) {
                                if (!fgseVar.F(str)) {
                                    fgseVar.m(this);
                                    return false;
                                }
                                fgseVar.n();
                                if (!fgseVar.ab(str)) {
                                    fgseVar.m(this);
                                }
                                fgseVar.V(str);
                                return true;
                            }
                            fgrv fgrvVar2 = fgseVar.m;
                            fgseVar.m = null;
                            if (fgrvVar2 == null || !fgseVar.F(str)) {
                                fgseVar.m(this);
                                return false;
                            }
                            fgseVar.n();
                            if (!fgseVar.ab(str)) {
                                fgseVar.m(this);
                            }
                            fgseVar.X(fgrvVar2);
                            return true;
                        case "p":
                            if (!fgseVar.E(str)) {
                                fgseVar.m(this);
                                fgseVar.ad(str);
                                return fgseVar.N(fgsrVar);
                            }
                            fgseVar.o(str);
                            if (!fgseVar.ab(str)) {
                                fgseVar.m(this);
                            }
                            fgseVar.V(str);
                            return true;
                        case "dd":
                        case "dt":
                            if (!fgseVar.F(str)) {
                                fgseVar.m(this);
                                return false;
                            }
                            fgseVar.o(str);
                            if (!fgseVar.ab(str)) {
                                fgseVar.m(this);
                            }
                            fgseVar.V(str);
                            return true;
                        case "h1":
                        case "h2":
                        case "h3":
                        case "h4":
                        case "h5":
                        case "h6":
                            String[] strArr = fgsf.i;
                            if (!fgseVar.I(strArr, fgse.a, null)) {
                                fgseVar.m(this);
                                return false;
                            }
                            fgseVar.o(str);
                            if (!fgseVar.ab(str)) {
                                fgseVar.m(this);
                            }
                            fgseVar.x(strArr);
                            return true;
                        case "br":
                            fgseVar.m(this);
                            fgseVar.ad("br");
                            return false;
                        default:
                            if (!fgre.g(str, fgsf.q)) {
                                if (fgre.g(str, fgsf.p)) {
                                    if (!fgseVar.F(str)) {
                                        fgseVar.m(this);
                                        return false;
                                    }
                                    fgseVar.n();
                                    if (!fgseVar.ab(str)) {
                                        fgseVar.m(this);
                                    }
                                    fgseVar.V(str);
                                    return true;
                                }
                                if (!fgre.g(str, fgsf.l)) {
                                    return f(fgsuVar, fgseVar);
                                }
                                if (!fgseVar.F("name")) {
                                    if (!fgseVar.F(str)) {
                                        fgseVar.m(this);
                                        return false;
                                    }
                                    fgseVar.n();
                                    if (!fgseVar.ab(str)) {
                                        fgseVar.m(this);
                                    }
                                    fgseVar.V(str);
                                    fgseVar.i();
                                }
                                return true;
                            }
                            String str4 = fgsrVar.b;
                            ?? r4 = fgseVar.x;
                            int i4 = 0;
                            while (i4 < 8) {
                                fgrs fgrsVarD = fgseVar.d(str4);
                                if (fgrsVarD == null) {
                                    return f(fgsuVar, fgseVar);
                                }
                                if (!fgseVar.L(fgrsVarD)) {
                                    fgseVar.m(this);
                                    fgseVar.C(fgrsVarD);
                                    return z3;
                                }
                                if (!fgseVar.F(fgrsVarD.n())) {
                                    fgseVar.m(this);
                                    return false;
                                }
                                if (fgseVar.Z() != fgrsVarD) {
                                    fgseVar.m(this);
                                }
                                int size = r4.size();
                                fgrs fgrsVar3 = null;
                                boolean z4 = false;
                                int iA = -1;
                                for (?? r13 = z3; r13 < size && r13 < 64; r13++) {
                                    fgrsVar = (fgrs) r4.get(r13);
                                    if (fgrsVar == fgrsVarD) {
                                        fgrsVar3 = (fgrs) r4.get(r13 - 1);
                                        iA = fgseVar.a(fgrsVar);
                                        z4 = z3;
                                    } else if (z4 && fgse.S(fgrsVar)) {
                                        if (fgrsVar != null) {
                                            fgseVar.V(fgrsVarD.n());
                                            fgseVar.C(fgrsVarD);
                                            return z3;
                                        }
                                        fgrs fgrsVarC = fgrsVar;
                                        fgrs fgrsVar4 = fgrsVarC;
                                        int i5 = 0;
                                        while (i5 < i3) {
                                            if (fgseVar.L(fgrsVarC)) {
                                                fgrsVarC = fgseVar.c(fgrsVarC);
                                            }
                                            if (!fgse.M(fgseVar.n, fgrsVarC)) {
                                                fgseVar.X(fgrsVarC);
                                                z2 = z3;
                                            } else if (fgrsVarC == fgrsVarD) {
                                                boolean z5 = z3;
                                                if (fgrsVar3 != null) {
                                                    if (fgre.g(fgrsVar3.n(), fgsf.r)) {
                                                        if (fgrsVar4.A() != null) {
                                                            fgrsVar4.T();
                                                        }
                                                        fgseVar.t(fgrsVar4);
                                                    } else {
                                                        if (fgrsVar4.A() != null) {
                                                            fgrsVar4.T();
                                                        }
                                                        fgrsVar3.K(fgrsVar4);
                                                    }
                                                }
                                                fgrs fgrsVar5 = new fgrs(fgrsVarD.e, fgseVar.y);
                                                fgrsVar5.v().h(fgrsVarD.v());
                                                fgrsVar5.L(fgrsVar.M());
                                                fgrsVar.K(fgrsVar5);
                                                fgseVar.C(fgrsVarD);
                                                fgseVar.A(fgrsVar5, iA);
                                                fgseVar.X(fgrsVarD);
                                                int iLastIndexOf = fgseVar.x.lastIndexOf(fgrsVar);
                                                fgqz.c(iLastIndexOf == -1 ? z5 : false);
                                                fgseVar.x.add(iLastIndexOf + 1, fgrsVar5);
                                                i4++;
                                                z3 = z5;
                                                i3 = 3;
                                            } else {
                                                z2 = z3;
                                                fgrs fgrsVar6 = new fgrs(fgseVar.aa(fgrsVarC.a(), fgsj.b), fgseVar.y);
                                                fgse.Y(fgseVar.n, fgrsVarC, fgrsVar6);
                                                fgse.Y(fgseVar.x, fgrsVarC, fgrsVar6);
                                                if (fgrsVar4 == fgrsVar) {
                                                    iA = fgseVar.a(fgrsVar6) + 1;
                                                }
                                                if (fgrsVar4.A() != null) {
                                                    fgrsVar4.T();
                                                }
                                                fgrsVar6.K(fgrsVar4);
                                                fgrsVarC = fgrsVar6;
                                                fgrsVar4 = fgrsVarC;
                                            }
                                            i5++;
                                            z3 = z2;
                                            i3 = 3;
                                        }
                                        boolean z52 = z3;
                                        if (fgrsVar3 != null) {
                                        }
                                        fgrs fgrsVar52 = new fgrs(fgrsVarD.e, fgseVar.y);
                                        fgrsVar52.v().h(fgrsVarD.v());
                                        fgrsVar52.L(fgrsVar.M());
                                        fgrsVar.K(fgrsVar52);
                                        fgseVar.C(fgrsVarD);
                                        fgseVar.A(fgrsVar52, iA);
                                        fgseVar.X(fgrsVarD);
                                        int iLastIndexOf2 = fgseVar.x.lastIndexOf(fgrsVar);
                                        fgqz.c(iLastIndexOf2 == -1 ? z52 : false);
                                        fgseVar.x.add(iLastIndexOf2 + 1, fgrsVar52);
                                        i4++;
                                        z3 = z52;
                                        i3 = 3;
                                    }
                                }
                                fgrsVar = null;
                                if (fgrsVar != null) {
                                }
                            }
                            return z3;
                    }
                }
                fgss fgssVar2 = (fgss) fgsuVar;
                String str5 = fgssVar2.b;
                int iHashCode2 = str5.hashCode();
                if (iHashCode2 != 97) {
                    if (iHashCode2 != 98) {
                        switch (iHashCode2) {
                            case -1644953643:
                                if (str5.equals("frameset")) {
                                    c = 5;
                                    break;
                                } else {
                                    c = 65535;
                                    break;
                                }
                            case -1377687758:
                                if (str5.equals("button")) {
                                    c = '\b';
                                    break;
                                }
                                break;
                            case -1191214428:
                                if (str5.equals("iframe")) {
                                    c = 17;
                                    break;
                                }
                                break;
                            case -1134665583:
                                if (str5.equals("keygen")) {
                                    c = '(';
                                    break;
                                }
                                break;
                            case -1010136971:
                                if (str5.equals("option")) {
                                    c = '!';
                                    break;
                                }
                                break;
                            case -1003243718:
                                if (str5.equals("textarea")) {
                                    c = 15;
                                    break;
                                }
                                break;
                            case -906021636:
                                if (str5.equals("select")) {
                                    c = 19;
                                    break;
                                }
                                break;
                            case -891985998:
                                if (str5.equals("strike")) {
                                    c = '2';
                                    break;
                                }
                                break;
                            case -891980137:
                                if (str5.equals("strong")) {
                                    c = '3';
                                    break;
                                }
                                break;
                            case -80773204:
                                if (str5.equals("optgroup")) {
                                    c = ' ';
                                    break;
                                }
                                break;
                            case 105:
                                if (str5.equals("i")) {
                                    c = '/';
                                    break;
                                }
                                break;
                            case 115:
                                if (str5.equals("s")) {
                                    c = '0';
                                    break;
                                }
                                break;
                            case 117:
                                if (str5.equals("u")) {
                                    c = '5';
                                    break;
                                }
                                break;
                            case 3152:
                                if (str5.equals("br")) {
                                    c = '%';
                                    break;
                                }
                                break;
                            case 3200:
                                if (str5.equals("dd")) {
                                    c = 30;
                                    break;
                                }
                                break;
                            case 3216:
                                if (str5.equals("dt")) {
                                    c = 31;
                                    break;
                                }
                                break;
                            case 3240:
                                if (str5.equals("em")) {
                                    c = '-';
                                    break;
                                }
                                break;
                            case 3338:
                                if (str5.equals("hr")) {
                                    c = '\f';
                                    break;
                                }
                                break;
                            case 3453:
                                if (str5.equals("li")) {
                                    c = 2;
                                    break;
                                }
                                break;
                            case 3646:
                                if (str5.equals("rp")) {
                                    c = '\"';
                                    break;
                                }
                                break;
                            case 3650:
                                if (str5.equals("rt")) {
                                    c = '#';
                                    break;
                                }
                                break;
                            case 3712:
                                if (str5.equals("tt")) {
                                    c = '4';
                                    break;
                                }
                                break;
                            case 97536:
                                if (str5.equals("big")) {
                                    c = '+';
                                    break;
                                }
                                break;
                            case 104387:
                                if (str5.equals("img")) {
                                    c = '\'';
                                    break;
                                }
                                break;
                            case 111267:
                                if (str5.equals("pre")) {
                                    c = 28;
                                    break;
                                }
                                break;
                            case 114276:
                                if (str5.equals("svg")) {
                                    c = 21;
                                    break;
                                }
                                break;
                            case 117511:
                                if (str5.equals("wbr")) {
                                    c = ')';
                                    break;
                                }
                                break;
                            case 118811:
                                if (str5.equals("xmp")) {
                                    c = 16;
                                    break;
                                }
                                break;
                            case 3002509:
                                if (str5.equals("area")) {
                                    c = '$';
                                    break;
                                }
                                break;
                            case 3029410:
                                if (str5.equals("body")) {
                                    c = 4;
                                    break;
                                }
                                break;
                            case 3059181:
                                if (str5.equals("code")) {
                                    c = ',';
                                    break;
                                }
                                break;
                            case 3148879:
                                if (str5.equals("font")) {
                                    c = '.';
                                    break;
                                }
                                break;
                            case 3148996:
                                if (str5.equals("form")) {
                                    c = 6;
                                    break;
                                }
                                break;
                            case 3213227:
                                if (str5.equals("html")) {
                                    c = 3;
                                    break;
                                }
                                break;
                            case 3344136:
                                if (str5.equals("math")) {
                                    c = 20;
                                    break;
                                }
                                break;
                            case 3386833:
                                if (str5.equals("nobr")) {
                                    c = '\t';
                                    break;
                                }
                                break;
                            case 3536714:
                                if (str5.equals("span")) {
                                    c = 1;
                                    break;
                                }
                                break;
                            case 96620249:
                                if (str5.equals("embed")) {
                                    c = '&';
                                    break;
                                }
                                break;
                            case 100313435:
                                if (str5.equals("image")) {
                                    c = '\r';
                                    break;
                                }
                                break;
                            case 100358090:
                                if (str5.equals("input")) {
                                    c = 11;
                                    break;
                                }
                                break;
                            case 109548807:
                                if (str5.equals("small")) {
                                    c = '1';
                                    break;
                                }
                                break;
                            case 110115790:
                                if (str5.equals("table")) {
                                    c = '\n';
                                    break;
                                }
                                break;
                            case 181975684:
                                if (str5.equals("listing")) {
                                    c = 29;
                                    break;
                                }
                                break;
                            case 1973234167:
                                if (str5.equals("plaintext")) {
                                    c = 7;
                                    break;
                                }
                                break;
                            case 2091304424:
                                if (str5.equals("isindex")) {
                                    c = 14;
                                    break;
                                }
                                break;
                            case 2115613112:
                                if (str5.equals("noembed")) {
                                    c = 18;
                                    break;
                                }
                                break;
                            default:
                                switch (iHashCode2) {
                                    case 3273:
                                        if (str5.equals("h1")) {
                                            c = 22;
                                            break;
                                        }
                                        break;
                                    case 3274:
                                        if (str5.equals("h2")) {
                                            c = 23;
                                            break;
                                        }
                                        break;
                                    case 3275:
                                        if (str5.equals("h3")) {
                                            c = 24;
                                            break;
                                        }
                                        break;
                                    case 3276:
                                        if (str5.equals("h4")) {
                                            c = 25;
                                            break;
                                        }
                                        break;
                                    case 3277:
                                        if (str5.equals("h5")) {
                                            c = 26;
                                            break;
                                        }
                                        break;
                                    case 3278:
                                        if (str5.equals("h6")) {
                                            c = 27;
                                            break;
                                        }
                                        break;
                                }
                        }
                    } else if (str5.equals("b")) {
                        c = '*';
                    }
                } else if (str5.equals("a")) {
                    c = 0;
                }
                switch (c) {
                    case 0:
                        if (fgseVar.d("a") != null) {
                            fgseVar.m(this);
                            fgseVar.ac("a");
                            fgrs fgrsVarE2 = fgseVar.e("a");
                            if (fgrsVarE2 != null) {
                                fgseVar.C(fgrsVarE2);
                                fgseVar.X(fgrsVarE2);
                            }
                        }
                        fgseVar.B();
                        fgseVar.y(fgseVar.f(fgssVar2));
                        return true;
                    case 1:
                        fgseVar.B();
                        fgseVar.f(fgssVar2);
                        return true;
                    case 2:
                        fgseVar.r = false;
                        ArrayList arrayList = fgseVar.x;
                        int size2 = arrayList.size() - 1;
                        while (true) {
                            if (size2 > 0) {
                                fgrs fgrsVar7 = (fgrs) arrayList.get(size2);
                                if (fgrsVar7.n().equals("li")) {
                                    fgseVar.ac("li");
                                } else if (!fgse.S(fgrsVar7) || fgre.g(fgrsVar7.n(), fgsf.j)) {
                                    size2--;
                                }
                            }
                        }
                        if (fgseVar.E("p")) {
                            fgseVar.ac("p");
                        }
                        fgseVar.f(fgssVar2);
                        return true;
                    case 3:
                        fgseVar.m(this);
                        if (fgseVar.K("template")) {
                            return false;
                        }
                        if (fgseVar.x.size() <= 0) {
                            return true;
                        }
                        fgrs fgrsVar8 = (fgrs) fgseVar.x.get(0);
                        if (!fgssVar2.p()) {
                            return true;
                        }
                        fgrg fgrgVar = new fgrg(fgssVar2.g);
                        while (fgrgVar.hasNext()) {
                            fgrf next = fgrgVar.next();
                            if (!fgrsVar8.W(next.a)) {
                                fgrsVar8.v().q(next);
                            }
                        }
                        return true;
                    case 4:
                        fgseVar.m(this);
                        ArrayList arrayList2 = fgseVar.x;
                        if (arrayList2.size() == 1) {
                            return false;
                        }
                        if ((arrayList2.size() > 2 && !((fgrs) arrayList2.get(1)).n().equals("body")) || fgseVar.K("template")) {
                            return false;
                        }
                        fgseVar.r = false;
                        if (!fgssVar2.p() || (fgrsVarE = fgseVar.e("body")) == null) {
                            return true;
                        }
                        fgrg fgrgVar2 = new fgrg(fgssVar2.g);
                        while (fgrgVar2.hasNext()) {
                            fgrf next2 = fgrgVar2.next();
                            if (!fgrsVarE.W(next2.a)) {
                                fgrsVarE.v().q(next2);
                            }
                        }
                        return true;
                    case 5:
                        fgseVar.m(this);
                        ArrayList arrayList3 = fgseVar.x;
                        if (arrayList3.size() == 1) {
                            return false;
                        }
                        if ((arrayList3.size() > 2 && !((fgrs) arrayList3.get(1)).n().equals("body")) || !fgseVar.r) {
                            return false;
                        }
                        fgrs fgrsVar9 = (fgrs) arrayList3.get(1);
                        if (fgrsVar9.A() != null) {
                            fgrsVar9.T();
                        }
                        while (arrayList3.size() > 1) {
                            arrayList3.remove(arrayList3.size() - 1);
                        }
                        fgseVar.f(fgssVar2);
                        fgseVar.i = InFrameset;
                        return true;
                    case 6:
                        if (fgseVar.m != null && !fgseVar.K("template")) {
                            fgseVar.m(this);
                            return false;
                        }
                        if (fgseVar.E("p")) {
                            fgseVar.Q();
                        }
                        fgseVar.R(fgssVar2, true, true);
                        return true;
                    case 7:
                        if (fgseVar.E("p")) {
                            fgseVar.ac("p");
                        }
                        fgseVar.f(fgssVar2);
                        fgseVar.v.q(fgsx.PLAINTEXT);
                        return true;
                    case '\b':
                        if (fgseVar.E("button")) {
                            fgseVar.m(this);
                            fgseVar.ac("button");
                            fgseVar.N(fgssVar2);
                            return true;
                        }
                        fgseVar.B();
                        fgseVar.f(fgssVar2);
                        fgseVar.r = false;
                        return true;
                    case '\t':
                        fgseVar.B();
                        if (fgseVar.F("nobr")) {
                            fgseVar.m(this);
                            fgseVar.ac("nobr");
                            fgseVar.B();
                        }
                        fgseVar.y(fgseVar.f(fgssVar2));
                        return true;
                    case '\n':
                        if (fgseVar.w.d != 2 && fgseVar.E("p")) {
                            fgseVar.ac("p");
                        }
                        fgseVar.f(fgssVar2);
                        fgseVar.r = false;
                        fgseVar.i = InTable;
                        return true;
                    case 11:
                        fgseVar.B();
                        if (!fgseVar.g(fgssVar2).hS(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE).equalsIgnoreCase("hidden")) {
                            fgseVar.r = false;
                        }
                        return true;
                    case '\f':
                        if (fgseVar.E("p")) {
                            fgseVar.ac("p");
                        }
                        fgseVar.g(fgssVar2);
                        fgseVar.r = false;
                        return true;
                    case '\r':
                        if (fgseVar.e("svg") == null) {
                            fgssVar2.q("img");
                            return fgseVar.N(fgssVar2);
                        }
                        fgseVar.f(fgssVar2);
                        return true;
                    case 14:
                        fgseVar.m(this);
                        if (fgseVar.m != null) {
                            return false;
                        }
                        fgseVar.ad("form");
                        if (fgssVar2.o(GroupManagementRequest.ACTION_TAG) && (fgrvVar = fgseVar.m) != null && fgssVar2.o(GroupManagementRequest.ACTION_TAG)) {
                            fgrvVar.v().p(GroupManagementRequest.ACTION_TAG, fgssVar2.g.d(GroupManagementRequest.ACTION_TAG));
                        }
                        fgseVar.ad("hr");
                        fgseVar.ad(ConversationSuggestion.SUGGESTION_PROPERTY_MAP_LABEL);
                        String strD = fgssVar2.o("prompt") ? fgssVar2.g.d("prompt") : "This is a searchable index. Enter search keywords: ";
                        fgsn fgsnVar2 = new fgsn();
                        fgsnVar2.a = strD;
                        fgseVar.N(fgsnVar2);
                        fgrh fgrhVar = new fgrh();
                        if (fgssVar2.p()) {
                            fgrg fgrgVar3 = new fgrg(fgssVar2.g);
                            while (fgrgVar3.hasNext()) {
                                fgrf next3 = fgrgVar3.next();
                                if (!fgre.g(next3.a, fgsf.n)) {
                                    fgrhVar.q(next3);
                                }
                            }
                        }
                        fgrhVar.p("name", "isindex");
                        fgss fgssVar3 = fgseVar.C;
                        if (fgseVar.z == fgssVar3) {
                            fgss fgssVar4 = new fgss();
                            fgssVar4.b(fgrhVar);
                            fgseVar.N(fgssVar4);
                        } else {
                            fgssVar3.a();
                            fgssVar3.b(fgrhVar);
                            fgseVar.N(fgssVar3);
                        }
                        fgseVar.ac(ConversationSuggestion.SUGGESTION_PROPERTY_MAP_LABEL);
                        fgseVar.ad("hr");
                        fgseVar.ac("form");
                        return true;
                    case 15:
                        fgseVar.f(fgssVar2);
                        if (!fgssVar2.f) {
                            fgseVar.v.q(fgsx.Rcdata);
                            fgseVar.v();
                            fgseVar.r = false;
                            fgseVar.i = Text;
                        }
                        return true;
                    case 16:
                        if (fgseVar.E("p")) {
                            fgseVar.ac("p");
                        }
                        fgseVar.B();
                        fgseVar.r = false;
                        v(fgssVar2, fgseVar);
                        return true;
                    case 17:
                        fgseVar.r = false;
                        v(fgssVar2, fgseVar);
                        return true;
                    case 18:
                        v(fgssVar2, fgseVar);
                        return true;
                    case 19:
                        fgseVar.B();
                        fgseVar.f(fgssVar2);
                        fgseVar.r = false;
                        if (fgssVar2.f) {
                            return true;
                        }
                        fgsg fgsgVar = fgseVar.i;
                        if (fgsgVar.equals(InTable) || fgsgVar.equals(InCaption) || fgsgVar.equals(InTableBody) || fgsgVar.equals(InRow) || fgsgVar.equals(InCell)) {
                            fgseVar.i = InSelectInTable;
                            return true;
                        }
                        fgseVar.i = InSelect;
                        return true;
                    case 20:
                        fgseVar.B();
                        fgseVar.f(fgssVar2);
                        return true;
                    case 21:
                        fgseVar.B();
                        fgseVar.f(fgssVar2);
                        return true;
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                        if (fgseVar.E("p")) {
                            fgseVar.ac("p");
                        }
                        if (fgre.g(fgseVar.Z().n(), fgsf.i)) {
                            fgseVar.m(this);
                            fgseVar.T();
                        }
                        fgseVar.f(fgssVar2);
                        return true;
                    case 28:
                    case 29:
                        if (fgseVar.E("p")) {
                            fgseVar.ac("p");
                        }
                        fgseVar.f(fgssVar2);
                        fgseVar.u.v("\n");
                        fgseVar.r = false;
                        return true;
                    case 30:
                    case 31:
                        fgseVar.r = false;
                        ArrayList arrayList4 = fgseVar.x;
                        int size3 = arrayList4.size();
                        int i6 = size3 - 1;
                        int i7 = i6 >= 24 ? size3 - 25 : 0;
                        while (true) {
                            if (i6 >= i7) {
                                fgrs fgrsVar10 = (fgrs) arrayList4.get(i6);
                                if (fgre.g(fgrsVar10.n(), fgsf.k)) {
                                    fgseVar.ac(fgrsVar10.n());
                                } else if (!fgse.S(fgrsVar10) || fgre.g(fgrsVar10.n(), fgsf.j)) {
                                    i6--;
                                }
                            }
                        }
                        if (fgseVar.E("p")) {
                            fgseVar.ac("p");
                        }
                        fgseVar.f(fgssVar2);
                        return true;
                    case ' ':
                    case '!':
                        if (fgseVar.ab("option")) {
                            fgseVar.ac("option");
                        }
                        fgseVar.B();
                        fgseVar.f(fgssVar2);
                        return true;
                    case '\"':
                    case '#':
                        if (!fgseVar.F("ruby")) {
                            return true;
                        }
                        fgseVar.n();
                        if (!fgseVar.ab("ruby")) {
                            fgseVar.m(this);
                            fgseVar.U();
                        }
                        fgseVar.f(fgssVar2);
                        return true;
                    case '$':
                    case '%':
                    case '&':
                    case Maneuver.TYPE_DESTINATION /* 39 */:
                    case '(':
                    case ')':
                        fgseVar.B();
                        fgseVar.g(fgssVar2);
                        fgseVar.r = false;
                        return true;
                    case '*':
                    case '+':
                    case ',':
                    case '-':
                    case '.':
                    case '/':
                    case '0':
                    case Maneuver.TYPE_FERRY_TRAIN_LEFT /* 49 */:
                    case '2':
                    case '3':
                    case '4':
                    case '5':
                        fgseVar.B();
                        fgseVar.y(fgseVar.f(fgssVar2));
                        return true;
                    default:
                        if (!fgsl.a.containsKey(str5)) {
                            fgseVar.f(fgssVar2);
                            return true;
                        }
                        if (fgre.g(str5, fgsf.h)) {
                            if (fgseVar.E("p")) {
                                fgseVar.ac("p");
                            }
                            fgseVar.f(fgssVar2);
                            return true;
                        }
                        if (fgre.g(str5, fgsf.g)) {
                            return fgseVar.O(fgsuVar, InHead);
                        }
                        if (fgre.g(str5, fgsf.l)) {
                            fgseVar.B();
                            fgseVar.f(fgssVar2);
                            fgseVar.u();
                            fgseVar.r = false;
                            return true;
                        }
                        if (fgre.g(str5, fgsf.m)) {
                            fgseVar.g(fgssVar2);
                            return true;
                        }
                        if (fgre.g(str5, fgsf.o)) {
                            fgseVar.m(this);
                            return false;
                        }
                        fgseVar.B();
                        fgseVar.f(fgssVar2);
                        return true;
                }
            case Text:
                if (fgsuVar.s()) {
                    fgseVar.r((fgsn) fgsuVar);
                    return true;
                }
                if (fgsuVar.v()) {
                    fgseVar.m(this);
                    fgseVar.T();
                    fgseVar.i = fgseVar.j;
                    return fgseVar.N(fgsuVar);
                }
                if (!fgsuVar.w()) {
                    return true;
                }
                fgseVar.T();
                fgseVar.i = fgseVar.j;
                return true;
            case InTable:
                if (fgsuVar.s() && fgre.g(fgseVar.Z().n(), fgsf.A)) {
                    fgseVar.w();
                    fgseVar.v();
                    fgseVar.i = InTableText;
                    return fgseVar.N(fgsuVar);
                }
                if (fgsuVar.t()) {
                    fgseVar.s((fgso) fgsuVar);
                    return true;
                }
                if (fgsuVar.u()) {
                    fgseVar.m(this);
                    return false;
                }
                if (!fgsuVar.x()) {
                    if (!fgsuVar.w()) {
                        if (!fgsuVar.v()) {
                            u(fgsuVar, fgseVar);
                            return true;
                        }
                        if (!fgseVar.ab("html")) {
                            return true;
                        }
                        fgseVar.m(this);
                        return true;
                    }
                    String str6 = ((fgsr) fgsuVar).b;
                    if (str6.equals("table")) {
                        if (!fgseVar.J(str6)) {
                            fgseVar.m(this);
                            return false;
                        }
                        fgseVar.V("table");
                        fgseVar.P();
                        return true;
                    }
                    if (fgre.g(str6, fgsf.z)) {
                        fgseVar.m(this);
                        return false;
                    }
                    if (str6.equals("template")) {
                        fgseVar.O(fgsuVar, InHead);
                        return true;
                    }
                    u(fgsuVar, fgseVar);
                    return true;
                }
                fgss fgssVar5 = (fgss) fgsuVar;
                String str7 = fgssVar5.b;
                if (str7.equals("caption")) {
                    fgseVar.k();
                    fgseVar.u();
                    fgseVar.f(fgssVar5);
                    fgseVar.i = InCaption;
                    return true;
                }
                if (str7.equals("colgroup")) {
                    fgseVar.k();
                    fgseVar.f(fgssVar5);
                    fgseVar.i = InColumnGroup;
                    return true;
                }
                if (str7.equals("col")) {
                    fgseVar.k();
                    fgseVar.ad("colgroup");
                    return fgseVar.N(fgsuVar);
                }
                if (fgre.g(str7, fgsf.s)) {
                    fgseVar.k();
                    fgseVar.f(fgssVar5);
                    fgseVar.i = InTableBody;
                    return true;
                }
                if (fgre.g(str7, fgsf.t)) {
                    fgseVar.k();
                    fgseVar.ad("tbody");
                    return fgseVar.N(fgsuVar);
                }
                if (str7.equals("table")) {
                    fgseVar.m(this);
                    if (!fgseVar.J(str7)) {
                        return false;
                    }
                    fgseVar.V(str7);
                    if (fgseVar.P()) {
                        return fgseVar.N(fgsuVar);
                    }
                    fgseVar.f(fgssVar5);
                    return true;
                }
                if (fgre.g(str7, fgsf.u)) {
                    return fgseVar.O(fgsuVar, InHead);
                }
                if (str7.equals("input")) {
                    if (fgssVar5.p() && fgssVar5.g.d(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE).equalsIgnoreCase("hidden")) {
                        fgseVar.g(fgssVar5);
                        return true;
                    }
                    u(fgsuVar, fgseVar);
                    return true;
                }
                if (!str7.equals("form")) {
                    u(fgsuVar, fgseVar);
                    return true;
                }
                fgseVar.m(this);
                if (fgseVar.m != null || fgseVar.K("template")) {
                    return false;
                }
                fgseVar.R(fgssVar5, false, false);
                return true;
            case InTableText:
                return g(fgsuVar, fgseVar);
            case InCaption:
                return h(fgsuVar, fgseVar);
            case InColumnGroup:
                return i(fgsuVar, fgseVar);
            case InTableBody:
                return j(fgsuVar, fgseVar);
            case InRow:
                return k(fgsuVar, fgseVar);
            case InCell:
                return l(fgsuVar, fgseVar);
            case InSelect:
                return m(fgsuVar, fgseVar);
            case InSelectInTable:
                return n(fgsuVar, fgseVar);
            case InTemplate:
                return o(fgsuVar, fgseVar);
            case AfterBody:
                return p(fgsuVar, fgseVar);
            case InFrameset:
                return q(fgsuVar, fgseVar);
            case AfterFrameset:
                return r(fgsuVar, fgseVar);
            case AfterAfterBody:
                return s(fgsuVar, fgseVar);
            case AfterAfterFrameset:
                if (fgsuVar.t()) {
                    fgseVar.s((fgso) fgsuVar);
                    return true;
                }
                if (fgsuVar.u() || w(fgsuVar) || (fgsuVar.x() && ((fgss) fgsuVar).b.equals("html"))) {
                    return fgseVar.O(fgsuVar, InBody);
                }
                if (fgsuVar.v()) {
                    return true;
                }
                if (fgsuVar.x() && ((fgss) fgsuVar).b.equals("noframes")) {
                    return fgseVar.O(fgsuVar, InHead);
                }
                fgseVar.m(this);
                return false;
            case ForeignContent:
                return true;
            default:
                throw null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final boolean b(fgsu fgsuVar, fgse fgseVar) {
        if (fgsuVar.u()) {
            fgseVar.m(this);
            return false;
        }
        if (fgsuVar.t()) {
            fgseVar.s((fgso) fgsuVar);
            return true;
        }
        if (w(fgsuVar)) {
            fgseVar.r((fgsn) fgsuVar);
            return true;
        }
        if (fgsuVar.x()) {
            fgss fgssVar = (fgss) fgsuVar;
            if (fgssVar.b.equals("html")) {
                fgseVar.f(fgssVar);
                fgseVar.i = BeforeHead;
                return true;
            }
        }
        if (fgsuVar.w() && fgre.g(((fgsr) fgsuVar).b, fgsf.e)) {
            return E(fgsuVar, fgseVar);
        }
        if (!fgsuVar.w()) {
            return E(fgsuVar, fgseVar);
        }
        fgseVar.m(this);
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final boolean c(fgsu fgsuVar, fgse fgseVar) {
        if (w(fgsuVar)) {
            fgseVar.r((fgsn) fgsuVar);
            return true;
        }
        if (fgsuVar.t()) {
            fgseVar.s((fgso) fgsuVar);
            return true;
        }
        if (fgsuVar.u()) {
            fgseVar.m(this);
            return false;
        }
        if (fgsuVar.x() && ((fgss) fgsuVar).b.equals("html")) {
            return InBody.a(fgsuVar, fgseVar);
        }
        if (fgsuVar.x()) {
            fgss fgssVar = (fgss) fgsuVar;
            if (fgssVar.b.equals("head")) {
                fgseVar.l = fgseVar.f(fgssVar);
                fgseVar.i = InHead;
                return true;
            }
        }
        if (fgsuVar.w() && fgre.g(((fgsr) fgsuVar).b, fgsf.e)) {
            fgseVar.ad("head");
            return fgseVar.N(fgsuVar);
        }
        if (fgsuVar.w()) {
            fgseVar.m(this);
            return false;
        }
        fgseVar.ad("head");
        return fgseVar.N(fgsuVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final boolean d(fgsu fgsuVar, fgse fgseVar) {
        if (w(fgsuVar)) {
            fgseVar.r((fgsn) fgsuVar);
            return true;
        }
        int i = fgsuVar.h;
        int i2 = i - 1;
        if (i == 0) {
            throw null;
        }
        if (i2 == 0) {
            fgseVar.m(this);
            return false;
        }
        if (i2 == 1) {
            fgss fgssVar = (fgss) fgsuVar;
            String str = fgssVar.b;
            if (str.equals("html")) {
                return InBody.a(fgsuVar, fgseVar);
            }
            if (fgre.g(str, fgsf.a)) {
                fgrs fgrsVarG = fgseVar.g(fgssVar);
                if (str.equals("base") && fgrsVarG.W("href") && !fgseVar.k) {
                    String strHR = fgrsVarG.hR("href");
                    if (strHR.length() != 0) {
                        fgseVar.y = strHR;
                        fgseVar.k = true;
                        fgseVar.w.U(strHR);
                    }
                }
            } else if (str.equals("meta")) {
                fgseVar.g(fgssVar);
            } else if (str.equals(ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_TITLE)) {
                fgseVar.v.q(fgsx.Rcdata);
                fgseVar.v();
                fgseVar.i = Text;
                fgseVar.f(fgssVar);
            } else if (fgre.g(str, fgsf.b)) {
                v(fgssVar, fgseVar);
            } else if (str.equals("noscript")) {
                fgseVar.f(fgssVar);
                fgseVar.i = InHeadNoscript;
            } else if (str.equals("script")) {
                fgseVar.v.q(fgsx.ScriptData);
                fgseVar.v();
                fgseVar.i = Text;
                fgseVar.f(fgssVar);
            } else {
                if (str.equals("head")) {
                    fgseVar.m(this);
                    return false;
                }
                if (!str.equals("template")) {
                    return F(fgsuVar, fgseVar);
                }
                fgseVar.f(fgssVar);
                fgseVar.u();
                fgseVar.r = false;
                fgsg fgsgVar = InTemplate;
                fgseVar.i = fgsgVar;
                fgseVar.z(fgsgVar);
            }
        } else if (i2 == 2) {
            String str2 = ((fgsr) fgsuVar).b;
            if (str2.equals("head")) {
                fgseVar.T();
                fgseVar.i = AfterHead;
            } else {
                if (fgre.g(str2, fgsf.c)) {
                    return F(fgsuVar, fgseVar);
                }
                if (!str2.equals("template")) {
                    fgseVar.m(this);
                    return false;
                }
                if (fgseVar.K(str2)) {
                    fgseVar.p(true);
                    if (!str2.equals(fgseVar.Z().n())) {
                        fgseVar.m(this);
                    }
                    fgseVar.V(str2);
                    fgseVar.i();
                    fgseVar.W();
                    fgseVar.P();
                } else {
                    fgseVar.m(this);
                }
            }
        } else {
            if (i2 != 3) {
                return F(fgsuVar, fgseVar);
            }
            fgseVar.s((fgso) fgsuVar);
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final boolean e(fgsu fgsuVar, fgse fgseVar) {
        if (fgsuVar.u()) {
            fgseVar.m(this);
        } else {
            if (fgsuVar.x() && ((fgss) fgsuVar).b.equals("html")) {
                return fgseVar.O(fgsuVar, InBody);
            }
            if (!fgsuVar.w() || !((fgsr) fgsuVar).b.equals("noscript")) {
                if (w(fgsuVar) || fgsuVar.t() || (fgsuVar.x() && fgre.g(((fgss) fgsuVar).b, fgsf.f))) {
                    return fgseVar.O(fgsuVar, InHead);
                }
                if (fgsuVar.w() && ((fgsr) fgsuVar).b.equals("br")) {
                    G(fgsuVar, fgseVar);
                    return true;
                }
                if ((fgsuVar.x() && fgre.g(((fgss) fgsuVar).b, fgsf.I)) || fgsuVar.w()) {
                    fgseVar.m(this);
                    return false;
                }
                G(fgsuVar, fgseVar);
                return true;
            }
            fgseVar.T();
            fgseVar.i = InHead;
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final boolean f(fgsu fgsuVar, fgse fgseVar) {
        fgrs fgrsVar;
        String str = ((fgsr) fgsuVar).b;
        ArrayList arrayList = fgseVar.x;
        if (fgseVar.e(str) == null) {
            fgseVar.m(this);
            return false;
        }
        int size = arrayList.size();
        do {
            size--;
            if (size < 0) {
                return true;
            }
            fgrsVar = (fgrs) arrayList.get(size);
            if (fgrsVar.n().equals(str)) {
                fgseVar.o(str);
                if (!fgseVar.ab(str)) {
                    fgseVar.m(this);
                }
                fgseVar.V(str);
                return true;
            }
        } while (!fgse.S(fgrsVar));
        fgseVar.m(this);
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final boolean g(fgsu fgsuVar, fgse fgseVar) {
        if (fgsuVar.h == 5) {
            fgsn fgsnVar = (fgsn) fgsuVar;
            if (fgsnVar.a.equals(y)) {
                fgseVar.m(this);
                return false;
            }
            fgseVar.p.add(fgsnVar.a);
            return true;
        }
        if (fgseVar.p.size() > 0) {
            for (String str : fgseVar.p) {
                if (fgre.h(str)) {
                    fgsn fgsnVar2 = new fgsn();
                    fgsnVar2.a = str;
                    fgseVar.r(fgsnVar2);
                } else {
                    fgseVar.m(this);
                    if (fgre.g(fgseVar.Z().n(), fgsf.A)) {
                        fgseVar.s = true;
                        fgsn fgsnVar3 = new fgsn();
                        fgsnVar3.a = str;
                        fgseVar.O(fgsnVar3, InBody);
                        fgseVar.s = false;
                    } else {
                        fgsn fgsnVar4 = new fgsn();
                        fgsnVar4.a = str;
                        fgseVar.O(fgsnVar4, InBody);
                    }
                }
            }
            fgseVar.w();
        }
        fgseVar.i = fgseVar.j;
        return fgseVar.N(fgsuVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final boolean h(fgsu fgsuVar, fgse fgseVar) {
        if (fgsuVar.w()) {
            fgsr fgsrVar = (fgsr) fgsuVar;
            if (fgsrVar.b.equals("caption")) {
                if (!fgseVar.J(fgsrVar.b)) {
                    fgseVar.m(this);
                    return false;
                }
                fgseVar.n();
                if (!fgseVar.ab("caption")) {
                    fgseVar.m(this);
                }
                fgseVar.V("caption");
                fgseVar.i();
                fgseVar.i = InTable;
                return true;
            }
        }
        if ((fgsuVar.x() && fgre.g(((fgss) fgsuVar).b, fgsf.y)) || (fgsuVar.w() && ((fgsr) fgsuVar).b.equals("table"))) {
            fgseVar.m(this);
            if (fgseVar.ac("caption")) {
                return fgseVar.N(fgsuVar);
            }
            return true;
        }
        if (!fgsuVar.w() || !fgre.g(((fgsr) fgsuVar).b, fgsf.J)) {
            return fgseVar.O(fgsuVar, InBody);
        }
        fgseVar.m(this);
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final boolean i(fgsu fgsuVar, fgse fgseVar) {
        if (w(fgsuVar)) {
            fgseVar.r((fgsn) fgsuVar);
            return true;
        }
        int i = fgsuVar.h;
        int i2 = i - 1;
        if (i == 0) {
            throw null;
        }
        if (i2 != 0) {
            char c = 0;
            char c2 = 65535;
            if (i2 == 1) {
                fgss fgssVar = (fgss) fgsuVar;
                String str = fgssVar.b;
                int iHashCode = str.hashCode();
                if (iHashCode == -1321546630) {
                    if (str.equals("template")) {
                        c = 2;
                    }
                    if (c == 0) {
                    }
                } else if (iHashCode != 98688) {
                    if (iHashCode != 3213227 || !str.equals("html")) {
                        c = 65535;
                    }
                    if (c == 0) {
                        return fgseVar.O(fgsuVar, InBody);
                    }
                    if (c == 1) {
                        fgseVar.g(fgssVar);
                    } else {
                        if (c != 2) {
                            return x(fgsuVar, fgseVar);
                        }
                        fgseVar.O(fgsuVar, InHead);
                    }
                } else {
                    if (str.equals("col")) {
                        c = 1;
                    }
                    if (c == 0) {
                    }
                }
            } else if (i2 == 2) {
                String str2 = ((fgsr) fgsuVar).b;
                int iHashCode2 = str2.hashCode();
                if (iHashCode2 != -1321546630) {
                    if (iHashCode2 == -636197633 && str2.equals("colgroup")) {
                        c2 = 0;
                    }
                } else if (str2.equals("template")) {
                    c2 = 1;
                }
                if (c2 != 0) {
                    if (c2 != 1) {
                        return x(fgsuVar, fgseVar);
                    }
                    fgseVar.O(fgsuVar, InHead);
                } else {
                    if (!fgseVar.ab(str2)) {
                        fgseVar.m(this);
                        return false;
                    }
                    fgseVar.T();
                    fgseVar.i = InTable;
                }
            } else if (i2 == 3) {
                fgseVar.s((fgso) fgsuVar);
            } else {
                if (i2 != 5) {
                    return x(fgsuVar, fgseVar);
                }
                if (!fgseVar.ab("html")) {
                    return x(fgsuVar, fgseVar);
                }
            }
        } else {
            fgseVar.m(this);
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final boolean j(fgsu fgsuVar, fgse fgseVar) {
        int i = fgsuVar.h;
        int i2 = i - 1;
        if (i == 0) {
            throw null;
        }
        if (i2 == 1) {
            fgss fgssVar = (fgss) fgsuVar;
            String str = fgssVar.b;
            if (!str.equals("tr")) {
                if (!fgre.g(str, fgsf.v)) {
                    return fgre.g(str, fgsf.B) ? y(fgsuVar, fgseVar) : z(fgsuVar, fgseVar);
                }
                fgseVar.m(this);
                fgseVar.ad("tr");
                return fgseVar.N(fgssVar);
            }
            fgseVar.j();
            fgseVar.f(fgssVar);
            fgseVar.i = InRow;
        } else {
            if (i2 != 2) {
                return z(fgsuVar, fgseVar);
            }
            String str2 = ((fgsr) fgsuVar).b;
            if (!fgre.g(str2, fgsf.H)) {
                if (str2.equals("table")) {
                    return y(fgsuVar, fgseVar);
                }
                if (!fgre.g(str2, fgsf.C)) {
                    return z(fgsuVar, fgseVar);
                }
                fgseVar.m(this);
                return false;
            }
            if (!fgseVar.J(str2)) {
                fgseVar.m(this);
                return false;
            }
            fgseVar.j();
            fgseVar.T();
            fgseVar.i = InTable;
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final boolean k(fgsu fgsuVar, fgse fgseVar) {
        if (fgsuVar.x()) {
            fgss fgssVar = (fgss) fgsuVar;
            String str = fgssVar.b;
            if (!fgre.g(str, fgsf.v)) {
                return fgre.g(str, fgsf.D) ? B(fgsuVar, fgseVar) : A(fgsuVar, fgseVar);
            }
            fgseVar.l();
            fgseVar.f(fgssVar);
            fgseVar.i = InCell;
            fgseVar.u();
            return true;
        }
        if (!fgsuVar.w()) {
            return A(fgsuVar, fgseVar);
        }
        String str2 = ((fgsr) fgsuVar).b;
        if (str2.equals("tr")) {
            if (!fgseVar.J(str2)) {
                fgseVar.m(this);
                return false;
            }
            fgseVar.l();
            fgseVar.T();
            fgseVar.i = InTableBody;
            return true;
        }
        if (str2.equals("table")) {
            return B(fgsuVar, fgseVar);
        }
        if (!fgre.g(str2, fgsf.s)) {
            if (!fgre.g(str2, fgsf.E)) {
                return A(fgsuVar, fgseVar);
            }
            fgseVar.m(this);
            return false;
        }
        if (!fgseVar.J(str2) || !fgseVar.J("tr")) {
            fgseVar.m(this);
            return false;
        }
        fgseVar.l();
        fgseVar.T();
        fgseVar.i = InTableBody;
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final boolean l(fgsu fgsuVar, fgse fgseVar) {
        if (!fgsuVar.w()) {
            if (!fgsuVar.x() || !fgre.g(((fgss) fgsuVar).b, fgsf.y)) {
                return C(fgsuVar, fgseVar);
            }
            if (fgseVar.J("td") || fgseVar.J("th")) {
                D(fgseVar);
                return fgseVar.N(fgsuVar);
            }
            fgseVar.m(this);
            return false;
        }
        String str = ((fgsr) fgsuVar).b;
        if (!fgre.g(str, fgsf.v)) {
            if (fgre.g(str, fgsf.w)) {
                fgseVar.m(this);
                return false;
            }
            if (!fgre.g(str, fgsf.x)) {
                return C(fgsuVar, fgseVar);
            }
            if (fgseVar.J(str)) {
                D(fgseVar);
                return fgseVar.N(fgsuVar);
            }
            fgseVar.m(this);
            return false;
        }
        if (!fgseVar.J(str)) {
            fgseVar.m(this);
            fgseVar.i = InRow;
            return false;
        }
        fgseVar.n();
        if (!fgseVar.ab(str)) {
            fgseVar.m(this);
        }
        fgseVar.V(str);
        fgseVar.i();
        fgseVar.i = InRow;
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final boolean m(fgsu fgsuVar, fgse fgseVar) {
        char c;
        int i = fgsuVar.h;
        int i2 = i - 1;
        if (i == 0) {
            throw null;
        }
        if (i2 == 0) {
            fgseVar.m(this);
            return false;
        }
        if (i2 == 1) {
            fgss fgssVar = (fgss) fgsuVar;
            String str = fgssVar.b;
            if (str.equals("html")) {
                return fgseVar.O(fgssVar, InBody);
            }
            if (str.equals("option")) {
                if (fgseVar.ab("option")) {
                    fgseVar.ac("option");
                }
                fgseVar.f(fgssVar);
            } else {
                if (!str.equals("optgroup")) {
                    if (str.equals("select")) {
                        fgseVar.m(this);
                        return fgseVar.ac("select");
                    }
                    if (fgre.g(str, fgsf.F)) {
                        fgseVar.m(this);
                        if (!fgseVar.H("select")) {
                            return false;
                        }
                        fgseVar.ac("select");
                        return fgseVar.N(fgssVar);
                    }
                    if (str.equals("script") || str.equals("template")) {
                        return fgseVar.O(fgsuVar, InHead);
                    }
                    fgseVar.m(this);
                    return false;
                }
                if (fgseVar.ab("option")) {
                    fgseVar.ac("option");
                }
                if (fgseVar.ab("optgroup")) {
                    fgseVar.ac("optgroup");
                }
                fgseVar.f(fgssVar);
            }
        } else if (i2 == 2) {
            String str2 = ((fgsr) fgsuVar).b;
            switch (str2.hashCode()) {
                case -1321546630:
                    if (!str2.equals("template")) {
                        c = 65535;
                        break;
                    } else {
                        c = 3;
                        break;
                    }
                case -1010136971:
                    if (str2.equals("option")) {
                        c = 1;
                        break;
                    }
                    break;
                case -906021636:
                    if (str2.equals("select")) {
                        c = 2;
                        break;
                    }
                    break;
                case -80773204:
                    if (str2.equals("optgroup")) {
                        c = 0;
                        break;
                    }
                    break;
            }
            if (c == 0) {
                if (fgseVar.ab("option") && fgseVar.c(fgseVar.Z()) != null && fgseVar.c(fgseVar.Z()).n().equals("optgroup")) {
                    fgseVar.ac("option");
                }
                if (fgseVar.ab("optgroup")) {
                    fgseVar.T();
                } else {
                    fgseVar.m(this);
                }
            } else if (c != 1) {
                if (c != 2) {
                    if (c == 3) {
                        return fgseVar.O(fgsuVar, InHead);
                    }
                    fgseVar.m(this);
                    return false;
                }
                if (!fgseVar.H(str2)) {
                    fgseVar.m(this);
                    return false;
                }
                fgseVar.V(str2);
                fgseVar.P();
            } else if (fgseVar.ab("option")) {
                fgseVar.T();
            } else {
                fgseVar.m(this);
            }
        } else if (i2 == 3) {
            fgseVar.s((fgso) fgsuVar);
        } else if (i2 == 4) {
            fgsn fgsnVar = (fgsn) fgsuVar;
            if (fgsnVar.a.equals(y)) {
                fgseVar.m(this);
                return false;
            }
            fgseVar.r(fgsnVar);
        } else {
            if (i2 != 5) {
                fgseVar.m(this);
                return false;
            }
            if (!fgseVar.ab("html")) {
                fgseVar.m(this);
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final boolean n(fgsu fgsuVar, fgse fgseVar) {
        if (fgsuVar.x() && fgre.g(((fgss) fgsuVar).b, fgsf.G)) {
            fgseVar.m(this);
            fgseVar.V("select");
            fgseVar.P();
            return fgseVar.N(fgsuVar);
        }
        if (fgsuVar.w()) {
            fgsr fgsrVar = (fgsr) fgsuVar;
            if (fgre.g(fgsrVar.b, fgsf.G)) {
                fgseVar.m(this);
                if (!fgseVar.J(fgsrVar.b)) {
                    return false;
                }
                fgseVar.V("select");
                fgseVar.P();
                return fgseVar.N(fgsuVar);
            }
        }
        return fgseVar.O(fgsuVar, InSelect);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final boolean o(fgsu fgsuVar, fgse fgseVar) {
        int i = fgsuVar.h;
        int i2 = i - 1;
        if (i == 0) {
            throw null;
        }
        if (i2 == 0) {
            fgseVar.O(fgsuVar, InBody);
        } else if (i2 == 1) {
            String str = ((fgss) fgsuVar).b;
            if (!fgre.g(str, fgsf.K)) {
                if (fgre.g(str, fgsf.L)) {
                    fgseVar.W();
                    fgsg fgsgVar = InTable;
                    fgseVar.z(fgsgVar);
                    fgseVar.i = fgsgVar;
                    return fgseVar.N(fgsuVar);
                }
                if (str.equals("col")) {
                    fgseVar.W();
                    fgsg fgsgVar2 = InColumnGroup;
                    fgseVar.z(fgsgVar2);
                    fgseVar.i = fgsgVar2;
                    return fgseVar.N(fgsuVar);
                }
                if (str.equals("tr")) {
                    fgseVar.W();
                    fgsg fgsgVar3 = InTableBody;
                    fgseVar.z(fgsgVar3);
                    fgseVar.i = fgsgVar3;
                    return fgseVar.N(fgsuVar);
                }
                if (str.equals("td") || str.equals("th")) {
                    fgseVar.W();
                    fgsg fgsgVar4 = InRow;
                    fgseVar.z(fgsgVar4);
                    fgseVar.i = fgsgVar4;
                    return fgseVar.N(fgsuVar);
                }
                fgseVar.W();
                fgsg fgsgVar5 = InBody;
                fgseVar.z(fgsgVar5);
                fgseVar.i = fgsgVar5;
                return fgseVar.N(fgsuVar);
            }
            fgseVar.O(fgsuVar, InHead);
        } else if (i2 != 2) {
            if (i2 != 3 && i2 != 4) {
                if (i2 == 5 && fgseVar.K("template")) {
                    fgseVar.m(this);
                    fgseVar.V("template");
                    fgseVar.i();
                    fgseVar.W();
                    fgseVar.P();
                    if (fgseVar.i != InTemplate && fgseVar.b() < 12) {
                        return fgseVar.N(fgsuVar);
                    }
                }
            }
        } else {
            if (!((fgsr) fgsuVar).b.equals("template")) {
                fgseVar.m(this);
                return false;
            }
            fgseVar.O(fgsuVar, InHead);
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final boolean p(fgsu fgsuVar, fgse fgseVar) {
        if (w(fgsuVar)) {
            fgseVar.r((fgsn) fgsuVar);
            return true;
        }
        if (fgsuVar.t()) {
            fgseVar.s((fgso) fgsuVar);
            return true;
        }
        if (fgsuVar.u()) {
            fgseVar.m(this);
            return false;
        }
        if (fgsuVar.x() && ((fgss) fgsuVar).b.equals("html")) {
            return fgseVar.O(fgsuVar, InBody);
        }
        if (fgsuVar.w() && ((fgsr) fgsuVar).b.equals("html")) {
            if (fgseVar.K("html")) {
                fgseVar.V("html");
            }
            fgseVar.i = AfterAfterBody;
            return true;
        }
        if (fgsuVar.v()) {
            return true;
        }
        fgseVar.m(this);
        fgseVar.D();
        return fgseVar.N(fgsuVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final boolean q(fgsu fgsuVar, fgse fgseVar) {
        char c;
        if (w(fgsuVar)) {
            fgseVar.r((fgsn) fgsuVar);
        } else if (fgsuVar.t()) {
            fgseVar.s((fgso) fgsuVar);
        } else {
            if (fgsuVar.u()) {
                fgseVar.m(this);
                return false;
            }
            if (fgsuVar.x()) {
                fgss fgssVar = (fgss) fgsuVar;
                String str = fgssVar.b;
                switch (str.hashCode()) {
                    case -1644953643:
                        if (!str.equals("frameset")) {
                            c = 65535;
                            break;
                        } else {
                            c = 1;
                            break;
                        }
                    case 3213227:
                        if (str.equals("html")) {
                            c = 0;
                            break;
                        }
                        break;
                    case 97692013:
                        if (str.equals("frame")) {
                            c = 2;
                            break;
                        }
                        break;
                    case 1192721831:
                        if (str.equals("noframes")) {
                            c = 3;
                            break;
                        }
                        break;
                }
                if (c == 0) {
                    return fgseVar.O(fgssVar, InBody);
                }
                if (c == 1) {
                    fgseVar.f(fgssVar);
                } else {
                    if (c != 2) {
                        if (c == 3) {
                            return fgseVar.O(fgssVar, InHead);
                        }
                        fgseVar.m(this);
                        return false;
                    }
                    fgseVar.g(fgssVar);
                }
            } else if (fgsuVar.w() && ((fgsr) fgsuVar).b.equals("frameset")) {
                if (fgseVar.ab("html")) {
                    fgseVar.m(this);
                    return false;
                }
                fgseVar.T();
                if (!fgseVar.ab("frameset")) {
                    fgseVar.i = AfterFrameset;
                }
            } else {
                if (!fgsuVar.v()) {
                    fgseVar.m(this);
                    return false;
                }
                if (!fgseVar.ab("html")) {
                    fgseVar.m(this);
                }
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final boolean r(fgsu fgsuVar, fgse fgseVar) {
        if (w(fgsuVar)) {
            fgseVar.r((fgsn) fgsuVar);
            return true;
        }
        if (fgsuVar.t()) {
            fgseVar.s((fgso) fgsuVar);
            return true;
        }
        if (fgsuVar.u()) {
            fgseVar.m(this);
            return false;
        }
        if (fgsuVar.x() && ((fgss) fgsuVar).b.equals("html")) {
            return fgseVar.O(fgsuVar, InBody);
        }
        if (fgsuVar.w() && ((fgsr) fgsuVar).b.equals("html")) {
            fgseVar.i = AfterAfterFrameset;
            return true;
        }
        if (fgsuVar.x() && ((fgss) fgsuVar).b.equals("noframes")) {
            return fgseVar.O(fgsuVar, InHead);
        }
        if (fgsuVar.v()) {
            return true;
        }
        fgseVar.m(this);
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final boolean s(fgsu fgsuVar, fgse fgseVar) {
        if (fgsuVar.t()) {
            fgseVar.s((fgso) fgsuVar);
            return true;
        }
        if (fgsuVar.u() || (fgsuVar.x() && ((fgss) fgsuVar).b.equals("html"))) {
            return fgseVar.O(fgsuVar, InBody);
        }
        if (w(fgsuVar)) {
            fgseVar.r((fgsn) fgsuVar);
            return true;
        }
        if (fgsuVar.v()) {
            return true;
        }
        fgseVar.m(this);
        fgseVar.D();
        return fgseVar.N(fgsuVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void u(fgsu fgsuVar, fgse fgseVar) {
        fgseVar.m(this);
        fgseVar.s = true;
        fgseVar.O(fgsuVar, InBody);
        fgseVar.s = false;
    }
}
