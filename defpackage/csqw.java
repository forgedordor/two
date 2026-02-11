package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import j$.util.DesugarCollections;
import java.io.Closeable;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csqw extends fcyz implements fdat {
    int a;
    final /* synthetic */ String b;
    final /* synthetic */ csrb c;
    Object d;
    final /* synthetic */ int e;
    final /* synthetic */ cspj f;
    private /* synthetic */ Object g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public csqw(fcxy fcxyVar, String str, csrb csrbVar, int i, cspj cspjVar) {
        super(2, fcxyVar);
        this.b = str;
        this.c = csrbVar;
        this.e = i;
        this.f = cspjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((csqw) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Class process forced to load method for inline: csrb.l(csrb, fcxy):java.lang.Object */
    /* JADX DEBUG: Class process forced to load method for inline: eyka.g(ezsl):void */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0188  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ezsm ezsmVar;
        csql csqlVar;
        Object objE;
        ezsn ezsnVar;
        csql csqlVar2;
        Closeable closeable;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            if (this.b.length() <= 0) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            csrb csrbVar = this.c;
            this.a = 1;
            obj = csrbVar.c(false, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i == 2) {
                ezsmVar = (ezsm) this.d;
                csqlVar = (csql) this.g;
                fctl.b(obj);
                evqs byteString = ((evyx) ((evyv) obj).build()).toByteString();
                ezsmVar.copyOnWrite();
                ezsn ezsnVar2 = (ezsn) ezsmVar.instance;
                ezsn ezsnVar3 = ezsn.a;
                ezsnVar2.h = byteString;
                evsn evsnVarBuild = ezsmVar.build();
                evsnVarBuild.getClass();
                csrb csrbVar2 = this.c;
                ezsn ezsnVar4 = (ezsn) evsnVarBuild;
                String str = csqlVar.c.c;
                str.getClass();
                this.g = ezsnVar4;
                this.d = csqlVar;
                this.a = 3;
                objE = csrbVar2.e(ezsnVar4, str, null, this);
                if (objE != fcylVar) {
                    ezsnVar = ezsnVar4;
                    obj = objE;
                    csqlVar2 = csqlVar;
                    ezsl ezslVar = (ezsl) ezso.a.createBuilder();
                    ezslVar.getClass();
                    eyka.c(csqlVar2.b, ezslVar);
                    eyka.d(csqlVar2.c, ezslVar);
                    DesugarCollections.unmodifiableList(((ezso) ezslVar.instance).g).getClass();
                    eyka.f(ezsnVar, ezslVar);
                    eyka.b((String) obj, ezslVar);
                    eyka.e(csqlVar2.d, ezslVar);
                    eyka.h(ezslVar);
                    ezso ezsoVarA = eyka.a(ezslVar);
                    if (eicg.b(u())) {
                    }
                }
                return fcylVar;
            }
            if (i != 3) {
                closeable = (Closeable) this.g;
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
            csqlVar2 = (csql) this.d;
            ezsnVar = (ezsn) this.g;
            fctl.b(obj);
            ezsl ezslVar2 = (ezsl) ezso.a.createBuilder();
            ezslVar2.getClass();
            eyka.c(csqlVar2.b, ezslVar2);
            eyka.d(csqlVar2.c, ezslVar2);
            DesugarCollections.unmodifiableList(((ezso) ezslVar2.instance).g).getClass();
            eyka.f(ezsnVar, ezslVar2);
            eyka.b((String) obj, ezslVar2);
            eyka.e(csqlVar2.d, ezslVar2);
            eyka.h(ezslVar2);
            ezso ezsoVarA2 = eyka.a(ezslVar2);
            if (eicg.b(u())) {
                throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
            }
            eieu eieuVarH = eiiy.h("TachyonSpamGrpc#isStrangerSpam#addSpamSignalV2");
            try {
                csrc csrcVar = (csrc) this.c.c.b();
                eyjy eyjyVar = csqlVar2.a;
                this.g = eieuVarH;
                this.d = null;
                this.a = 4;
                obj = csrcVar.a(eyjyVar, ezsoVarA2, this);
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
        csql csqlVar3 = (csql) obj;
        if (csqlVar3 == null) {
            return null;
        }
        ezsmVar = (ezsm) ezsn.a.createBuilder();
        felv felvVar = felv.STRANGER_DANGER;
        ezsmVar.copyOnWrite();
        ((ezsn) ezsmVar.instance).c = felvVar.a();
        int i2 = this.e;
        ezsmVar.copyOnWrite();
        ((ezsn) ezsmVar.instance).g = felp.a(i2);
        csrb csrbVar3 = this.c;
        ezol ezolVarA = csrbVar3.a(this.b);
        ezsmVar.copyOnWrite();
        ezsn ezsnVar5 = (ezsn) ezsmVar.instance;
        ezsnVar5.d = ezolVarA;
        ezsnVar5.b = 1 | ezsnVar5.b;
        evvp evvpVarA = cssu.a(((cogw) csrbVar3.b.b()).f().toEpochMilli());
        ezsmVar.copyOnWrite();
        ezsn ezsnVar6 = (ezsn) ezsmVar.instance;
        evvpVarA.getClass();
        ezsnVar6.f = evvpVarA;
        ezsnVar6.b |= 2;
        ezsmVar.copyOnWrite();
        ((ezsn) ezsmVar.instance).i = felg.a(3);
        evyv evyvVar = (evyv) evyx.a.createBuilder();
        evyvVar.getClass();
        csrbVar3.k(evyvVar);
        cspj cspjVar = this.f;
        ConversationIdType conversationIdType = cspjVar.e;
        csrbVar3.i(evyvVar, conversationIdType, cspjVar.c);
        this.g = csqlVar3;
        this.d = ezsmVar;
        this.a = 2;
        Object objJ = csrbVar3.j(evyvVar, conversationIdType, this);
        if (objJ != fcylVar) {
            csqlVar = csqlVar3;
            obj = objJ;
            evqs byteString2 = ((evyx) ((evyv) obj).build()).toByteString();
            ezsmVar.copyOnWrite();
            ezsn ezsnVar22 = (ezsn) ezsmVar.instance;
            ezsn ezsnVar32 = ezsn.a;
            ezsnVar22.h = byteString2;
            evsn evsnVarBuild2 = ezsmVar.build();
            evsnVarBuild2.getClass();
            csrb csrbVar22 = this.c;
            ezsn ezsnVar42 = (ezsn) evsnVarBuild2;
            String str2 = csqlVar.c.c;
            str2.getClass();
            this.g = ezsnVar42;
            this.d = csqlVar;
            this.a = 3;
            objE = csrbVar22.e(ezsnVar42, str2, null, this);
            if (objE != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        csqw csqwVar = new csqw(fcxyVar, this.b, this.c, this.e, this.f);
        csqwVar.g = obj;
        return csqwVar;
    }
}
