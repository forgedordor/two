package defpackage;

import android.content.Context;
import android.net.Uri;
import android.provider.Telephony;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class whe {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/AttachmentSecurityFilter");
    private static final String e;
    private static final cczi f;
    public final Context b;
    public final fcyh c;
    public final cqmr d;
    private final fcyh g;
    private final bxle h;
    private final Set i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        String authority = Telephony.Mms.CONTENT_URI.getAuthority();
        authority.getClass();
        e = authority;
        f = cdag.h(cdag.b, "allow_forwarding_and_sharing_authority_kill_switch", false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public whe(Context context, fcyh fcyhVar, fcyh fcyhVar2, cqmr cqmrVar, bxle bxleVar) {
        context.getClass();
        fcyhVar.getClass();
        fcyhVar2.getClass();
        cqmrVar.getClass();
        bxleVar.getClass();
        this.b = context;
        this.g = fcyhVar;
        this.c = fcyhVar2;
        this.d = cqmrVar;
        this.h = bxleVar;
        fcxk fcxkVar = new fcxk();
        fcxkVar.add(e);
        fcxkVar.add(bxlg.a(context));
        fcxkVar.add(bxlk.a(context));
        fcxkVar.add(amsx.a(context));
        if (!((Boolean) f.e()).booleanValue()) {
            fcxkVar.add(bxleVar.a);
        }
        this.i = fcwm.a(fcxkVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: dltd */
    /* JADX DEBUG: Multi-variable search result rejected for r6v19, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b8, code lost:
    
        if (((java.lang.Boolean) r7).booleanValue() != false) goto L31;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00af -> B:36:0x00b2). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(dltd dltdVar, fcxy fcxyVar) throws Throwable {
        whb whbVar;
        List listB;
        Iterator it;
        Iterator it2;
        if (fcxyVar instanceof whb) {
            whbVar = (whb) fcxyVar;
            int i = whbVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                whbVar.d = i - Integer.MIN_VALUE;
            } else {
                whbVar = new whb(this, fcxyVar);
            }
        }
        Object objB = whbVar.b;
        Object obj = fcyl.a;
        int i2 = whbVar.d;
        boolean z = false;
        if (i2 == 0) {
            fctl.b(objB);
            if (dltdVar instanceof dltn) {
                listB = fcva.b(Uri.parse(dltdVar.f()));
            } else if (dltdVar instanceof dohq) {
                listB = fcva.b(Uri.parse(((dohq) dltdVar).f()));
            } else {
                if (!(dltdVar instanceof dohr)) {
                    ekrw ekrwVarI = a.i();
                    ekrwVarI.X(eksq.a, "BugleComposeRow2");
                    ((ekrd) ekrwVarI.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/AttachmentSecurityFilter", "isAllowed", 102, "AttachmentSecurityFilter.kt")).t("AttachmentSecurityFilter unable to inspect URI for %s", dltdVar);
                    return false;
                }
                Iterable iterableC = ((dohr) dltdVar).c();
                ArrayList arrayList = new ArrayList(fcva.p(iterableC, 10));
                Iterator it3 = iterableC.iterator();
                while (it3.hasNext()) {
                    arrayList.add(Uri.parse(((dohq) it3.next()).f()));
                }
                listB = arrayList;
            }
            if (!listB.isEmpty()) {
                it = listB.iterator();
                if (it.hasNext()) {
                    Uri uri = (Uri) it.next();
                    uri.getClass();
                    whbVar.a = it;
                    whbVar.d = 1;
                    objB = b(uri, whbVar);
                    it2 = it;
                    if (objB == obj) {
                        return obj;
                    }
                    it = it2;
                }
            }
            z = true;
            return Boolean.valueOf(z);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Object obj2 = whbVar.a;
        fctl.b(objB);
        it2 = obj2;
        it = it2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Uri uri, fcxy fcxyVar) throws Throwable {
        whc whcVar;
        Throwable th;
        eieu eieuVar;
        if (fcxyVar instanceof whc) {
            whcVar = (whc) fcxyVar;
            int i = whcVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                whcVar.c = i - Integer.MIN_VALUE;
            } else {
                whcVar = new whc(this, fcxyVar);
            }
        }
        Object obj = whcVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = whcVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            eieu eieuVarH = eiiy.h("AttachmentSecurityFilter#isAllowedUri");
            try {
                if (fdbq.f(uri.getScheme(), "content") && fcva.az(this.i, uri.getAuthority())) {
                    fczl.a(eieuVarH, null);
                    return true;
                }
                fcyh fcyhVarA = eicg.a(this.g);
                whd whdVar = new whd(null, this, uri);
                whcVar.d = eieuVarH;
                whcVar.c = 1;
                Object objA = fdin.a(fcyhVarA, whdVar, whcVar);
                if (objA == fcylVar) {
                    return fcylVar;
                }
                obj = objA;
                eieuVar = eieuVarH;
            } catch (Throwable th2) {
                th = th2;
                eieuVar = eieuVarH;
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = whcVar.d;
            try {
                fctl.b(obj);
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    fczl.a(eieuVar, th);
                    throw th4;
                }
            }
        }
        Boolean boolValueOf = Boolean.valueOf(!((Boolean) obj).booleanValue());
        fczl.a(eieuVar, null);
        return boolValueOf;
    }
}
