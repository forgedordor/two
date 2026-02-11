package com.google.android.apps.messaging.contacts.corp;

import android.content.Context;
import android.database.Cursor;
import android.provider.ContactsContract;
import android.telephony.PhoneNumberUtils;
import androidx.work.WorkerParameters;
import com.google.android.apps.messaging.contacts.corp.CorpContactsRefreshWorker;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.ains;
import defpackage.brvp;
import defpackage.bxkp;
import defpackage.cdag;
import defpackage.cogw;
import defpackage.cqbd;
import defpackage.cqce;
import defpackage.cqiz;
import defpackage.ehli;
import defpackage.eieh;
import defpackage.eigp;
import defpackage.eiju;
import defpackage.eijx;
import defpackage.ejxr;
import defpackage.eosc;
import defpackage.eygg;
import defpackage.fcsu;
import defpackage.qaq;
import j$.time.Duration;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class CorpContactsRefreshWorker extends qaq {
    public static final ejxr e = cdag.v("block_ditto_content_observer_if_large_updates");
    public static final cqce f = cqce.g("Bugle", "CorpContactsRefreshWorker");
    public static final Duration g = Duration.ofHours(24);
    public final cqiz h;
    public final fcsu i;
    public final cogw j;
    public final bxkp k;
    public final eygg l;
    public final fcsu m;
    public final fcsu n;
    public long o;
    private final ains p;
    private final eosc q;
    private final eigp r;

    /* compiled from: PG */
    public interface a {
        eosc A();

        eygg B();

        fcsu C();

        fcsu D();

        fcsu E();

        eigp b();

        ains w();

        bxkp x();

        cogw y();

        cqiz z();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CorpContactsRefreshWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        a aVar = (a) ehli.a(context, a.class);
        this.h = aVar.z();
        this.i = aVar.C();
        this.p = aVar.w();
        this.j = aVar.y();
        this.k = aVar.x();
        this.q = aVar.A();
        this.r = aVar.b();
        this.l = aVar.B();
        this.m = aVar.D();
        this.n = aVar.E();
        cqbd cqbdVarA = f.a();
        cqbdVarA.I("Created CorpContactsRefreshWorker.");
        cqbdVarA.r();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String c(Cursor cursor, String str) {
        return cursor.getString(cursor.getColumnIndexOrThrow(str));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qaq
    public final ListenableFuture b() {
        eieh eiehVarC = this.r.c("CorpContactsRefreshWorker#startWork", "com/google/android/apps/messaging/contacts/corp/CorpContactsRefreshWorker", "startWork", 160);
        try {
            eiju eijuVarG = eijx.g(new Callable() { // from class: udy
                /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
                /* JADX WARN: Removed duplicated region for block: B:37:0x00f7  */
                @Override // java.util.concurrent.Callable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object call() {
                    Optional optionalOf;
                    Cursor cursorA;
                    String strC;
                    cqbd cqbdVarC = CorpContactsRefreshWorker.f.c();
                    cqbdVarC.I("Starting execution of CorpContactsRefreshWorker.");
                    cqbdVarC.r();
                    CorpContactsRefreshWorker corpContactsRefreshWorker = this.a;
                    corpContactsRefreshWorker.o = corpContactsRefreshWorker.j.a();
                    bsbo bsboVarE = ParticipantsTable.e();
                    bsboVarE.A("CorpContactsRefreshWorker#doWork");
                    bsboVarE.s();
                    bsboVarE.h(new Function() { // from class: udx
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            bsbx bsbxVar = (bsbx) obj;
                            ejxr ejxrVar = CorpContactsRefreshWorker.e;
                            bsbxVar.ap(new dqty("participants.contact_id", 10, -1L));
                            bsbxVar.ap(new dqpn("participants.normalized_destination", 6));
                            return bsbxVar;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    brzj brzjVar = (brzj) bsboVarE.b().p();
                    try {
                        ArrayList arrayList = new ArrayList();
                        while (brzjVar.moveToNext()) {
                            brvp brvpVarC = ((ParticipantsTable.BindData) brzjVar.cQ()).C();
                            String str = brvpVarC.f;
                            if (str != null && (ejwk.c(brvpVarC.r) || brvpVarC.q <= -1)) {
                                final alqm alqmVarQ = ((alrj) corpContactsRefreshWorker.m.b()).q(brvpVarC.a());
                                if (!alqmVarQ.C()) {
                                    final cqiz cqizVar = corpContactsRefreshWorker.h;
                                    ecem.b();
                                    if (((crma) cqizVar.d.b()).h()) {
                                        Cursor cursorA2 = new bacf(cqizVar.c, ContactsContract.Directory.ENTERPRISE_CONTENT_URI, cqjb.b, "authority= 'com.google.android.gms.people.gal.provider'", null, null).a();
                                        if (cursorA2 != null) {
                                            try {
                                                if (cursorA2.moveToFirst()) {
                                                    if (cursorA2.getCount() > 1) {
                                                        ekrw ekrwVarJ = cqiz.a.j();
                                                        ekrwVarJ.X(eksq.a, "Bugle");
                                                        ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/util/contact/ContactUtil", "getCorpDirectory", 465, "ContactUtil.java")).q("Multiple corp directories found; using first result");
                                                    }
                                                    optionalOf = Optional.of(cqjb.c(cursorA2));
                                                    cursorA2.close();
                                                } else {
                                                    if (cursorA2 != null) {
                                                        cursorA2.close();
                                                    }
                                                    optionalOf = Optional.empty();
                                                }
                                            } finally {
                                            }
                                        }
                                    } else {
                                        optionalOf = Optional.empty();
                                    }
                                    boolean z = false;
                                    for (cqjc cqjcVar : (List) optionalOf.map(new Function() { // from class: cqir
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Function
                                        /* renamed from: andThen */
                                        public final /* synthetic */ Function mo536andThen(Function function) {
                                            return Function$CC.$default$andThen(this, function);
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Function
                                        public final Object apply(Object obj) {
                                            alqm alqmVar = alqmVarQ;
                                            return cqizVar.g(alqmVar.o(), (cqjb) obj, null);
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ Function compose(Function function) {
                                            return Function$CC.$default$compose(this, function);
                                        }
                                    }).map(new Function() { // from class: udz
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Function
                                        /* renamed from: andThen */
                                        public final /* synthetic */ Function mo536andThen(Function function) {
                                            return Function$CC.$default$andThen(this, function);
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Function
                                        public final Object apply(Object obj) {
                                            return ekgb.r((cqjc) obj);
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ Function compose(Function function) {
                                            return Function$CC.$default$compose(this, function);
                                        }
                                    }).orElseGet(new Supplier() { // from class: uea
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Supplier
                                        public final Object get() {
                                            int i = ekgb.d;
                                            return ekoe.a;
                                        }
                                    })) {
                                        try {
                                            cursorA = cqjcVar.a();
                                        } catch (Exception e2) {
                                            CorpContactsRefreshWorker.f.s("Wasn't able to update participant, skipping.", e2);
                                        }
                                        if (cursorA != null && !z) {
                                            try {
                                                if (cursorA.moveToFirst()) {
                                                    while (true) {
                                                        if (PhoneNumberUtils.compare(str, CorpContactsRefreshWorker.c(cursorA, "data1")) && (strC = CorpContactsRefreshWorker.c(cursorA, "lookup")) != null) {
                                                            String strC2 = CorpContactsRefreshWorker.c(cursorA, "display_name");
                                                            brvpVarC.D(strC);
                                                            fcsu fcsuVar = corpContactsRefreshWorker.n;
                                                            ((chsl) fcsuVar.b()).a(brvpVarC, CorpContactsRefreshWorker.c(cursorA, "photo_thumb_uri"));
                                                            chsl.b(brvpVarC, strC2, null);
                                                            brvpVarC.p(cqjcVar.b().a());
                                                            corpContactsRefreshWorker.k.b(brvpVarC.a());
                                                            z = true;
                                                            break;
                                                        }
                                                        if (!cursorA.moveToNext()) {
                                                            break;
                                                        }
                                                    }
                                                }
                                                cursorA.close();
                                            } finally {
                                            }
                                        } else if (cursorA != null) {
                                            cursorA.close();
                                        }
                                    }
                                    if (z || corpContactsRefreshWorker.l(brvpVarC)) {
                                        arrayList.add(brvpVarC.a);
                                    }
                                } else if (corpContactsRefreshWorker.l(brvpVarC)) {
                                    arrayList.add(brvpVarC.a);
                                }
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            cqbd cqbdVarA = CorpContactsRefreshWorker.f.a();
                            cqbdVarA.I("Updated participants.");
                            cqbdVarA.L("changedParticipants", arrayList);
                            cqbdVarA.r();
                            if (((Boolean) ((cczi) CorpContactsRefreshWorker.e.get()).e()).booleanValue()) {
                                fcsu fcsuVar2 = corpContactsRefreshWorker.i;
                                ekhx ekhxVarE = ((bakt) fcsuVar2.b()).E(arrayList);
                                Iterator it = ((Set) corpContactsRefreshWorker.l.b()).iterator();
                                while (it.hasNext()) {
                                    ((cmnq) it.next()).b(ekhxVarE.size());
                                }
                                eieu eieuVarK = eiiy.k("ConversationDatabaseOperations#refreshConversations");
                                try {
                                    ueb uebVar = new ueb(corpContactsRefreshWorker, ekhxVarE.size());
                                    try {
                                        ((bakt) fcsuVar2.b()).Q(ekhxVarE);
                                        uebVar.close();
                                        eieuVarK.close();
                                    } finally {
                                    }
                                } finally {
                                }
                            } else {
                                ((bakt) corpContactsRefreshWorker.i.b()).S(arrayList);
                            }
                        }
                        brzjVar.close();
                        cqbd cqbdVarC2 = CorpContactsRefreshWorker.f.c();
                        cqbdVarC2.I("Finished execution of CorpContactsRefreshWorker.");
                        cqbdVarC2.r();
                        corpContactsRefreshWorker.k("Bugle.CorpContactsRefreshWorker.Success.Latency");
                        return new qao();
                    } finally {
                    }
                }
            }, this.q);
            eiehVarC.close();
            return eijuVarG;
        } catch (Throwable th) {
            try {
                eiehVarC.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qaq
    public final void d() {
        cqbd cqbdVarA = f.a();
        cqbdVarA.I("Execution of CorpContactsRefreshWorker was stopped.");
        cqbdVarA.r();
        k("Bugle.CorpContactsRefreshWorker.Stopped.Latency");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(String str) {
        this.p.g(str, this.j.a() - this.o);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean l(brvp brvpVar) {
        if (brvpVar.r == null || brvpVar.q != -2) {
            return false;
        }
        brvpVar.u(null);
        brvpVar.D(null);
        brvpVar.N(null);
        brvpVar.p(-1L);
        this.k.b(brvpVar.a());
        return true;
    }
}
