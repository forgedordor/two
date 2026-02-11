package defpackage;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Bundle;
import android.provider.BlockedNumberContract;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.logging.Level;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cpii {
    public static final /* synthetic */ int c = 0;
    private static final Uri d = BlockedNumberContract.BlockedNumbers.CONTENT_URI;
    private static final String[] e = {"e164_number", "original_number"};
    public final fcsu a;
    public volatile boolean b;
    private final fcsu f;
    private final fcsu g;
    private final fcsu h;
    private final fcsu i;
    private final fcsu j;
    private final fcsu k;
    private final fcsu l;
    private final fcsu m;
    private final fcsu n;
    private final fcsu o;
    private final fcsu p;
    private final fdjx q;
    private final eizx r;
    private volatile Set s;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cpii(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11, fcsu fcsuVar12, fcsu fcsuVar13, fdjx fdjxVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        fcsuVar8.getClass();
        fcsuVar9.getClass();
        fcsuVar10.getClass();
        fcsuVar11.getClass();
        fcsuVar12.getClass();
        fcsuVar13.getClass();
        fdjxVar.getClass();
        this.f = fcsuVar;
        this.a = fcsuVar2;
        this.g = fcsuVar3;
        this.h = fcsuVar4;
        this.i = fcsuVar6;
        this.j = fcsuVar7;
        this.k = fcsuVar8;
        this.l = fcsuVar9;
        this.m = fcsuVar10;
        this.n = fcsuVar11;
        this.o = fcsuVar12;
        this.p = fcsuVar13;
        this.q = fdjxVar;
        this.r = new eizx();
        this.s = fcvq.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void f(Set set, boolean z) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            e((String) it.next(), z);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        cpid cpidVar;
        eieu eieuVar;
        if (fcxyVar instanceof cpid) {
            cpidVar = (cpid) fcxyVar;
            int i = cpidVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cpidVar.c = i - Integer.MIN_VALUE;
            } else {
                cpidVar = new cpid(this, fcxyVar);
            }
        }
        cpid cpidVar2 = cpidVar;
        Object obj = cpidVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cpidVar2.c;
        if (i2 == 0) {
            fctl.b(obj);
            eieu eieuVarH = eiiy.h("BlockListResolver#getUpdatedList#querySystem");
            try {
                egqi egqiVar = (egqi) this.m.b();
                Uri uri = d;
                uri.getClass();
                String[] strArr = e;
                Bundle bundle = new Bundle();
                cpie cpieVar = new cpie(this);
                cpidVar2.d = eieuVarH;
                cpidVar2.c = 1;
                Object objC = egqiVar.c(uri, strArr, bundle, cpieVar, cpidVar2);
                if (objC == fcylVar) {
                    return fcylVar;
                }
                eieuVar = eieuVarH;
                obj = objC;
            } catch (Throwable th) {
                th = th;
                eieuVar = eieuVarH;
                auvh.h(((cden) this.l.b()).b(th));
                fczl.a(eieuVar, null);
                return null;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = cpidVar2.d;
            try {
                fctl.b(obj);
            } catch (Throwable th2) {
                th = th2;
                try {
                    auvh.h(((cden) this.l.b()).b(th));
                    fczl.a(eieuVar, null);
                    return null;
                } finally {
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (ekgb) obj) {
            String str = (String) obj2;
            str.getClass();
            if (str.length() > 0) {
                arrayList.add(obj2);
            }
        }
        Set setAv = fcva.av(arrayList);
        fczl.a(eieuVar, null);
        return setAv;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) {
        cpif cpifVar;
        eieu eieuVar;
        Throwable th;
        eieu eieuVar2;
        if (fcxyVar instanceof cpif) {
            cpifVar = (cpif) fcxyVar;
            int i = cpifVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cpifVar.c = i - Integer.MIN_VALUE;
            } else {
                cpifVar = new cpif(this, fcxyVar);
            }
        }
        Object obj = cpifVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cpifVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            eieu eieuVarH = eiiy.h("BlockListResolver#migrateContactsIfNeeded");
            try {
                fcsu fcsuVar = this.g;
                if (((cpiz) fcsuVar.b()).e()) {
                    fczl.a(eieuVarH, null);
                    return true;
                }
                if (!((cpiz) fcsuVar.b()).c()) {
                    fczl.a(eieuVarH, null);
                    return false;
                }
                final cpiz cpizVar = (cpiz) fcsuVar.b();
                eiju eijuVarG = eijx.g(new Callable() { // from class: cpiy
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        cpiz cpizVar2 = cpizVar;
                        if (cpizVar2.d() || !cpizVar2.c()) {
                            return false;
                        }
                        bsbo bsboVarE = ParticipantsTable.e();
                        bsboVarE.A("hasUnmigratedBlockedContacts");
                        bsboVarE.h(new Function() { // from class: cpir
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj2) {
                                bsbx bsbxVar = (bsbx) obj2;
                                eksp ekspVar = cpiz.a;
                                bsbxVar.c();
                                return bsbxVar;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        return Boolean.valueOf(bsboVarE.b().U());
                    }
                }, cpizVar.f);
                eijuVarG.getClass();
                cpifVar.d = eieuVarH;
                cpifVar.c = 1;
                Object objC = fdxs.c(eijuVarG, cpifVar);
                if (objC != fcylVar) {
                    eieuVar2 = eieuVarH;
                    obj = objC;
                }
                return fcylVar;
            } catch (Throwable th2) {
                eieuVar = eieuVarH;
                th = th2;
                throw th;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = cpifVar.d;
            try {
                fctl.b(obj);
                fczl.a(eieuVar, null);
                return true;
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
        eieuVar2 = cpifVar.d;
        try {
            fctl.b(obj);
        } catch (Throwable th5) {
            th = th5;
            eieuVar = eieuVar2;
            throw th;
        }
        if (((Boolean) obj).booleanValue()) {
            ((acgu) this.n.b()).a(31);
        }
        final cpiz cpizVar2 = (cpiz) this.g.b();
        Runnable runnable = new Runnable() { // from class: cpis
            /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                eieu eieuVarK = eiiy.k("BlockedParticipantsUtil#copyBlockedParticipantsToSystem");
                cpiz cpizVar3 = cpizVar2;
                try {
                    cqaz.h();
                    bsbo bsboVarE = ParticipantsTable.e();
                    bsboVarE.A("copyBlockedParticipantsToSystem");
                    bsboVarE.h(new Function() { // from class: cpiw
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            bsbx bsbxVar = (bsbx) obj2;
                            eksp ekspVar = cpiz.a;
                            bsbxVar.c();
                            return bsbxVar;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    bsboVarE.e(new Function() { // from class: cpix
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            brzh brzhVar = (brzh) obj2;
                            eksp ekspVar = cpiz.a;
                            return new brzi[]{brzhVar.f, brzhVar.g};
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    brzj brzjVar = (brzj) bsboVarE.b().p();
                    try {
                        ContentValues contentValues = new ContentValues();
                        while (brzjVar.moveToNext()) {
                            contentValues.clear();
                            contentValues.put("e164_number", brzjVar.p());
                            contentValues.put("original_number", brzjVar.q());
                            try {
                                try {
                                    cpizVar3.d.getContentResolver().insert(BlockedNumberContract.BlockedNumbers.CONTENT_URI, contentValues);
                                } catch (IllegalArgumentException e2) {
                                    ((eksl) ((eksl) ((eksl) cpiz.a.i()).g(e2)).h("com/google/android/apps/messaging/shared/util/block/BlockedParticipantsUtil", "copyBlockedParticipantsToSystem", 318, "BlockedParticipantsUtil.java")).q("copyBlockedParticipantsToSystem: phone unexpectedly fails CTS and does not properly implement a ContentResolver at content://com.android.blockednumber/blocked");
                                }
                            } catch (SQLiteException e3) {
                                ((eksl) ((eksl) cpiz.a.a(Level.SEVERE).g(e3)).h("com/google/android/apps/messaging/shared/util/block/BlockedParticipantsUtil", "copyBlockedParticipantsToSystem", 316, "BlockedParticipantsUtil.java")).q("copyBlockedParticipantsToSystem: inserting dupe?");
                            }
                        }
                        brzjVar.close();
                        eieuVarK.close();
                    } finally {
                    }
                } catch (Throwable th6) {
                    try {
                        eieuVarK.close();
                    } catch (Throwable th7) {
                        th6.addSuppressed(th7);
                    }
                    throw th6;
                }
            }
        };
        eosc eoscVar = cpizVar2.e;
        eiju eijuVarH = eijx.f(runnable, eoscVar).h(new ejvr() { // from class: cpit
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj2) {
                cpizVar2.b(true);
                return null;
            }
        }, eoscVar);
        cpifVar.d = eieuVar2;
        cpifVar.c = 2;
        if (fdxs.c(eijuVarH, cpifVar) != fcylVar) {
            eieuVar = eieuVar2;
            fczl.a(eieuVar, null);
            return true;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        cpig cpigVar;
        if (fcxyVar instanceof cpig) {
            cpigVar = (cpig) fcxyVar;
            int i = cpigVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cpigVar.c = i - Integer.MIN_VALUE;
            } else {
                cpigVar = new cpig(this, fcxyVar);
            }
        }
        Object objA = cpigVar.a;
        Object obj = fcyl.a;
        int i2 = cpigVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            cpigVar.c = 1;
            objA = a(cpigVar);
            if (objA == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        Set set = (Set) objA;
        if (set == null) {
            return fctx.a;
        }
        eieu eieuVarH = eiiy.h("BlockListResolver#resolve#transformNewBlockList");
        try {
            Set set2 = this.s;
            this.s = set;
            Set setAt = fcva.at(this.s, set2);
            Set setAt2 = fcva.at(set2, this.s);
            f(setAt, true);
            f(setAt2, false);
            fczl.a(eieuVarH, null);
            return fctx.a;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() {
        auvh.h(auvw.a(ejaa.a(this.q, this.r, new cpih(this, null))));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(String str, boolean z) {
        ParticipantsTable.BindData bindDataD = ((bbca) this.j.b()).d(str);
        ConversationIdType conversationIdType = (ConversationIdType) ((avpc) this.i.b()).o(str).orElseGet(new Supplier() { // from class: cpia
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Supplier
            public final Object get() {
                int i = cpii.c;
                return barn.a;
            }
        });
        cryl crylVarB = ((cryk) this.o.b()).b(bindDataD, ((bakt) this.p.b()).s(conversationIdType));
        str.getClass();
        ((cpjp) this.f.b()).b(cpim.a(z, str, true, true, crylVarB, 3, 8, 2, 4));
        if (z || bindDataD == null || !bindDataD.aa() || !csdm.a(bindDataD.o()).e()) {
            return;
        }
        if (!conversationIdType.b()) {
            ((cruf) this.h.b()).b(cruh.b(false, conversationIdType, bindDataD.R(), null, true, true, elka.CONVERSATION_FROM_UNBLOCK_ACTION, crylVarB, null, 3, 8, 2, 52));
            return;
        }
        String strR = bindDataD.R();
        if (strR == null || fdgn.H(strR)) {
            return;
        }
        csea cseaVar = (csea) this.k.b();
        String strR2 = bindDataD.R();
        strR2.getClass();
        cseaVar.j(new cspo(strR2), csdl.b, false);
    }
}
