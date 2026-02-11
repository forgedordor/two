package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import java.io.Closeable;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csqv extends fcyz implements fdat {
    int a;
    final /* synthetic */ String b;
    final /* synthetic */ ConversationIdType c;
    final /* synthetic */ csrb d;
    final /* synthetic */ int e;
    private /* synthetic */ Object f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public csqv(fcxy fcxyVar, String str, ConversationIdType conversationIdType, csrb csrbVar, int i) {
        super(2, fcxyVar);
        this.b = str;
        this.c = conversationIdType;
        this.d = csrbVar;
        this.e = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((csqv) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0165  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        csql csqlVar;
        Closeable closeable;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            if (this.b.length() <= 0) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (this.c.b()) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            csrb csrbVar = this.d;
            this.a = 1;
            obj = csrbVar.c(true, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                closeable = (Closeable) this.f;
                try {
                    fctl.b(obj);
                    fczl.a(closeable, null);
                    return obj;
                } catch (Throwable th) {
                    th = th;
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        fczl.a(closeable, th);
                        throw th2;
                    }
                }
            }
            csqlVar = (csql) this.f;
            fctl.b(obj);
            String str = (String) obj;
            eztj eztjVar = (eztj) eztk.a.createBuilder();
            eztjVar.getClass();
            eztjVar.copyOnWrite();
            eztk eztkVar = (eztk) eztjVar.instance;
            eztkVar.c = csqlVar.b;
            eztkVar.b |= 1;
            String str2 = this.b;
            str2.getClass();
            eztjVar.copyOnWrite();
            ((eztk) eztjVar.instance).d = str2;
            csrb csrbVar2 = this.d;
            fcsu fcsuVar = csrbVar2.d;
            float fA = csem.c(this.c, false).a();
            eztjVar.copyOnWrite();
            ((eztk) eztjVar.instance).f = fA;
            String strA = ((csem) fcsuVar.b()).a();
            strA.getClass();
            eztjVar.copyOnWrite();
            ((eztk) eztjVar.instance).g = strA;
            String strB = ((csem) fcsuVar.b()).b();
            eztjVar.copyOnWrite();
            ((eztk) eztjVar.instance).h = strB;
            str.getClass();
            eztjVar.copyOnWrite();
            ((eztk) eztjVar.instance).e = str;
            eztjVar.copyOnWrite();
            ((eztk) eztjVar.instance).i = felg.a(5);
            evyp evypVar = (evyp) evyr.a.createBuilder();
            int i2 = this.e;
            evypVar.copyOnWrite();
            evyr evyrVar = (evyr) evypVar.instance;
            evyrVar.c = i2 - 1;
            evyrVar.b = 1 | evyrVar.b;
            evqs byteString = ((evyr) evypVar.build()).toByteString();
            eztjVar.copyOnWrite();
            ((eztk) eztjVar.instance).j = byteString;
            eztjVar.copyOnWrite();
            eztk eztkVar2 = (eztk) eztjVar.instance;
            eztkVar2.k = csqlVar.d;
            eztkVar2.b = 2 | eztkVar2.b;
            evsn evsnVarBuild = eztjVar.build();
            evsnVarBuild.getClass();
            eztk eztkVar3 = (eztk) evsnVarBuild;
            if (eicg.b(u())) {
                throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
            }
            eieu eieuVarH = eiiy.h("TachyonSpamGrpc#getUrlSpamState#getUrlState");
            try {
                csrc csrcVar = (csrc) csrbVar2.c.b();
                eyjy eyjyVar = csqlVar.a;
                this.f = eieuVarH;
                this.a = 3;
                obj = csrcVar.e(eyjyVar, eztkVar3, this);
                if (obj != fcylVar) {
                    closeable = eieuVarH;
                    fczl.a(closeable, null);
                    return obj;
                }
                return fcylVar;
            } catch (Throwable th3) {
                th = th3;
                closeable = eieuVarH;
                throw th;
            }
        }
        fctl.b(obj);
        csqlVar = (csql) obj;
        if (csqlVar == null) {
            return null;
        }
        csrb csrbVar3 = this.d;
        String str3 = csqlVar.b.c;
        str3.getClass();
        this.f = csqlVar;
        this.a = 2;
        obj = csrbVar3.d(str3, this);
        if (obj != fcylVar) {
            String str4 = (String) obj;
            eztj eztjVar2 = (eztj) eztk.a.createBuilder();
            eztjVar2.getClass();
            eztjVar2.copyOnWrite();
            eztk eztkVar4 = (eztk) eztjVar2.instance;
            eztkVar4.c = csqlVar.b;
            eztkVar4.b |= 1;
            String str22 = this.b;
            str22.getClass();
            eztjVar2.copyOnWrite();
            ((eztk) eztjVar2.instance).d = str22;
            csrb csrbVar22 = this.d;
            fcsu fcsuVar2 = csrbVar22.d;
            float fA2 = csem.c(this.c, false).a();
            eztjVar2.copyOnWrite();
            ((eztk) eztjVar2.instance).f = fA2;
            String strA2 = ((csem) fcsuVar2.b()).a();
            strA2.getClass();
            eztjVar2.copyOnWrite();
            ((eztk) eztjVar2.instance).g = strA2;
            String strB2 = ((csem) fcsuVar2.b()).b();
            eztjVar2.copyOnWrite();
            ((eztk) eztjVar2.instance).h = strB2;
            str4.getClass();
            eztjVar2.copyOnWrite();
            ((eztk) eztjVar2.instance).e = str4;
            eztjVar2.copyOnWrite();
            ((eztk) eztjVar2.instance).i = felg.a(5);
            evyp evypVar2 = (evyp) evyr.a.createBuilder();
            int i22 = this.e;
            evypVar2.copyOnWrite();
            evyr evyrVar2 = (evyr) evypVar2.instance;
            evyrVar2.c = i22 - 1;
            evyrVar2.b = 1 | evyrVar2.b;
            evqs byteString2 = ((evyr) evypVar2.build()).toByteString();
            eztjVar2.copyOnWrite();
            ((eztk) eztjVar2.instance).j = byteString2;
            eztjVar2.copyOnWrite();
            eztk eztkVar22 = (eztk) eztjVar2.instance;
            eztkVar22.k = csqlVar.d;
            eztkVar22.b = 2 | eztkVar22.b;
            evsn evsnVarBuild2 = eztjVar2.build();
            evsnVarBuild2.getClass();
            eztk eztkVar32 = (eztk) evsnVarBuild2;
            if (eicg.b(u())) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        csqv csqvVar = new csqv(fcxyVar, this.b, this.c, this.d, this.e);
        csqvVar.f = obj;
        return csqvVar;
    }
}
