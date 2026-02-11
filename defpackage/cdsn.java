package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import j$.util.Optional;
import java.io.IOException;
import java.net.URL;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cdsn {
    private static final ekrg c = ekrg.c("com/google/android/apps/messaging/shared/linkpreview/LinkPreviewGenerator");
    private static final dzfh d = new dzfh("LinkPreviewFetchLatency");
    public final fcsu a;
    public final fdjx b;
    private final cdsk e;
    private final cogw f;
    private final fcsu g;
    private final fcsu h;
    private final fcsu i;
    private final cdso j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cdsn(cdsk cdskVar, cogw cogwVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fdjx fdjxVar, cdso cdsoVar, fcsu fcsuVar4) {
        cogwVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fdjxVar.getClass();
        this.e = cdskVar;
        this.f = cogwVar;
        this.g = fcsuVar;
        this.h = fcsuVar2;
        this.a = fcsuVar3;
        this.b = fdjxVar;
        this.j = cdsoVar;
        this.i = fcsuVar4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void b(MessageCoreData messageCoreData, String str) {
        bbfz bbfzVar = (bbfz) this.g.b();
        String[] strArr = bpxj.a;
        bpvi bpviVar = new bpvi();
        bpviVar.n(messageCoreData.C());
        bpviVar.o(str);
        bpviVar.f(Long.MAX_VALUE);
        bpviVar.k(true);
        bbfzVar.b(bpviVar.a(), messageCoreData.A());
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, MessageCoreData messageCoreData, int i, String str2, fcxy fcxyVar) throws Throwable {
        cdsl cdslVar;
        String str3;
        cdso cdsoVar;
        String strConcat;
        feza fezaVar;
        int i2;
        boolean zA;
        URL url;
        URL url2;
        feyt feytVarB;
        dzub dzubVar;
        MessageCoreData messageCoreData2;
        String str4 = str;
        MessageCoreData messageCoreData3 = messageCoreData;
        int i3 = i;
        if (fcxyVar instanceof cdsl) {
            cdslVar = (cdsl) fcxyVar;
            int i4 = cdslVar.d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                cdslVar.d = i4 - Integer.MIN_VALUE;
            } else {
                cdslVar = new cdsl(this, fcxyVar);
            }
        }
        Object obj = cdslVar.b;
        fcyl fcylVar = fcyl.a;
        int i5 = cdslVar.d;
        if (i5 == 0) {
            fctl.b(obj);
            dzub dzubVarD = ((dzuc) this.i.b()).d();
            try {
                cdsoVar = this.j;
                strConcat = fdgn.G(str4, "://", false) ? str4 : "https://".concat(String.valueOf(str4));
                strConcat.getClass();
                fezaVar = new feza();
            } catch (IOException e) {
                e = e;
                str3 = "fetchExtractAndStore";
            }
            try {
                if (fdgn.l(strConcat, "ws:", true)) {
                    String strSubstring = strConcat.substring(3);
                    strSubstring.getClass();
                    strConcat = "http:".concat(strSubstring);
                } else if (fdgn.l(strConcat, "wss:", true)) {
                    String strSubstring2 = strConcat.substring(4);
                    strSubstring2.getClass();
                    strConcat = "https:".concat(strSubstring2);
                }
                char[] cArr = feyq.a;
                fezaVar.h(feyp.b(strConcat));
                fezaVar.b("User-Agent", "Mozilla/5.0 (Linux; Android; Mobile) AppleWebKit/537.36 (KHTML, like Gecko) Mobile Safari/537.36 GoogleMessages/15.1");
                if (str2 != null) {
                    fezaVar.b("Accept-Language", str2);
                }
                fezh fezhVarA = new ffaj(cdsoVar.a, fezaVar.a()).a();
                String str5 = "";
                if (fezhVarA.a()) {
                    try {
                        i2 = fezhVarA.d;
                        fezk fezkVar = fezhVarA.g;
                        feyt feytVarB2 = fezkVar != null ? fezkVar.b() : null;
                        zA = fezhVarA.a();
                        URL urlG = fezhVarA.a.a.g();
                        if (fezkVar != null) {
                            fffb fffbVarC = fezkVar.c();
                            try {
                                String strL = fffbVarC.l(fezr.n(fffbVarC, fezkVar.e()));
                                url = urlG;
                                fczl.a(fffbVarC, null);
                                str5 = strL;
                            } finally {
                            }
                        } else {
                            url = urlG;
                        }
                        fezhVarA.f.b("Content-Language");
                        fczl.a(fezhVarA, null);
                        url2 = url;
                        feytVarB = feytVarB2;
                    } finally {
                    }
                } else {
                    int i6 = fezhVarA.d;
                    fezk fezkVar2 = fezhVarA.g;
                    feytVarB = fezkVar2 != null ? fezkVar2.b() : null;
                    zA = fezhVarA.a();
                    URL urlG2 = fezhVarA.a.a.g();
                    if (fezkVar2 != null) {
                        fffb fffbVarC2 = fezkVar2.c();
                        try {
                            String strL2 = fffbVarC2.l(fezr.n(fffbVarC2, fezkVar2.e()));
                            fczl.a(fffbVarC2, null);
                            str5 = strL2;
                        } finally {
                        }
                    }
                    fezhVarA.f.b("Content-Language");
                    url2 = urlG2;
                    i2 = i6;
                }
                if (!zA || feytVarB == null) {
                    ekrw ekrwVarH = c.h();
                    ekrwVarH.X(eksq.a, "Bugle");
                    ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/linkpreview/LinkPreviewGenerator", "fetchExtractAndStore", 93, "LinkPreviewGenerator.kt")).w("Fetch failed code=%s, contentType=%s", i2, feytVarB);
                    b(messageCoreData3, str4);
                    ((dzuc) this.i.b()).f(dzubVarD, d, null, dzua.UNKNOWN);
                    ((bbgw) this.h.b()).g(messageCoreData3, 14, i3);
                    return cbcw.k();
                }
                cdsk cdskVar = this.e;
                cdslVar.e = str4;
                cdslVar.a = messageCoreData3;
                cdslVar.g = i3;
                cdslVar.f = dzubVarD;
                cdslVar.d = 1;
                Object objA = cdskVar.a(str5, url2, feytVarB, cdslVar);
                if (objA == fcylVar) {
                    return fcylVar;
                }
                obj = objA;
                dzubVar = dzubVarD;
                messageCoreData2 = messageCoreData3;
            } catch (IOException e2) {
                e = e2;
                str3 = "fetchExtractAndStore";
                ekrw ekrwVarH2 = c.h();
                ekrwVarH2.X(eksq.a, "Bugle");
                ((ekrd) ((ekrd) ekrwVarH2).g(e).h("com/google/android/apps/messaging/shared/linkpreview/LinkPreviewGenerator", str3, 77, "LinkPreviewGenerator.kt")).q("Fetch failed on I/O");
                Optional optionalC = bbfz.c(messageCoreData3.C());
                if (optionalC.isPresent() && ((bbgw) this.h.b()).f((bpvd) optionalC.get())) {
                    b(messageCoreData3, str4);
                }
                ((bbgw) this.h.b()).g(messageCoreData3, 13, i3);
                ((dzuc) this.i.b()).f(dzubVarD, d, null, dzua.ERROR);
                return cbcw.m();
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dzubVar = cdslVar.f;
            int i7 = cdslVar.g;
            Object obj2 = cdslVar.a;
            String str6 = cdslVar.e;
            fctl.b(obj);
            i3 = i7;
            str4 = str6;
            messageCoreData2 = obj2;
        }
        cdsf cdsfVar = (cdsf) obj;
        String[] strArr = bpxj.a;
        bpvi bpviVar = new bpvi();
        bpviVar.n(messageCoreData2.C());
        bpviVar.o(str4);
        bpviVar.f(this.f.f().toEpochMilli() + TimeUnit.DAYS.toMillis(29L));
        bpviVar.m(cdsfVar.a);
        bpviVar.h(cdsfVar.b);
        bpviVar.j(cdsfVar.c);
        URL url3 = cdsfVar.d;
        bpviVar.i(url3.getHost());
        bpviVar.g(url3.toString());
        bpvd bpvdVarA = bpviVar.a();
        ((bbfz) this.g.b()).b(bpvdVarA, messageCoreData2.A());
        ((bbgw) this.h.b()).h(messageCoreData2, bpvdVarA, i3);
        ((dzuc) this.i.b()).f(dzubVar, d, null, dzua.SUCCESS);
        return cbcw.i();
    }
}
