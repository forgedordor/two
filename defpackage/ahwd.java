package defpackage;

import android.content.Context;
import j$.time.Duration;
import j$.time.Instant;
import j$.util.DesugarCollections;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ahwd {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/restore/RestoreWorkflowSettingsService");
    public final fcyh b;
    public final fcsu c;
    public final cogw d;
    public final fdjx e;
    public final Context f;
    public final fcsu g;
    public final fdjx h;
    public final awgx i;
    public final ahzu j;
    private final fcsu k;
    private final fcsu l;
    private final fcsu m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ahwd(fcyh fcyhVar, fcsu fcsuVar, cogw cogwVar, fdjx fdjxVar, Context context, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fdjx fdjxVar2, awgx awgxVar, fcsu fcsuVar5, ahzv ahzvVar) {
        fcyhVar.getClass();
        fcsuVar.getClass();
        cogwVar.getClass();
        fdjxVar.getClass();
        context.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fdjxVar2.getClass();
        awgxVar.getClass();
        fcsuVar5.getClass();
        ahzvVar.getClass();
        this.b = fcyhVar;
        this.c = fcsuVar;
        this.d = cogwVar;
        this.e = fdjxVar;
        this.f = context;
        this.k = fcsuVar2;
        this.g = fcsuVar3;
        this.l = fcsuVar4;
        this.h = fdjxVar2;
        this.i = awgxVar;
        this.m = fcsuVar5;
        this.j = ahzvVar.a(a, null, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final long A(final UUID uuid) {
        btqt btqtVarA = btqy.a();
        btqtVarA.A("getRestoreWorkflowExecutionIdSync");
        btqtVarA.c(new Function() { // from class: ahtz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                btqx btqxVar = (btqx) obj;
                btqxVar.b(Optional.of(uuid));
                return btqxVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        btor btorVar = (btor) btqtVarA.b().l();
        if (btorVar != null) {
            return btorVar.k();
        }
        throw new ahui(uuid);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void B(btqx btqxVar) {
        aiaf aiafVar = aiaf.COMPLETE_SUCCESS;
        btqxVar.ap(new dqty("restore_workflow_executions.status", 9, Integer.valueOf(aiafVar == null ? 0 : aiafVar.q)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean x(btor btorVar) {
        return btorVar.n().compareTo(aiaf.COMPLETE_SUCCESS) < 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ahto y(btor btorVar) {
        btorVar.aA(1, "session_id");
        Object objOrElseThrow = btorVar.b.orElseThrow();
        objOrElseThrow.getClass();
        UUID uuid = (UUID) objOrElseThrow;
        aiaf aiafVarN = btorVar.n();
        aiafVarN.getClass();
        btorVar.aA(2, "feature");
        aiba aibaVar = btorVar.c;
        aibaVar.getClass();
        btorVar.aA(4, "start_time");
        Instant instant = btorVar.e;
        instant.getClass();
        btorVar.aA(5, "finish_time");
        Instant instant2 = btorVar.f;
        aiaa aiaaVarM = btorVar.m();
        btorVar.aA(7, "initial_messages_version");
        long j = btorVar.h;
        btorVar.aA(8, "status_timestamp");
        Instant instant3 = btorVar.i;
        instant3.getClass();
        btorVar.aA(9, "last_attachment_request_timestamp");
        Instant instant4 = btorVar.j;
        instant4.getClass();
        btorVar.aA(10, "config");
        aiay aiayVar = btorVar.k;
        if (aiayVar == null) {
            aiayVar = aiay.a;
            aiayVar.getClass();
        }
        btorVar.aA(11, "cleaned_up");
        return new ahto(uuid, aibaVar, aiafVarN, instant, instant2, aiaaVarM, j, instant3, instant4, aiayVar, btorVar.l);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final File a(UUID uuid, ahzy ahzyVar, String str) {
        return new File(c(uuid), "original_message_" + ahzyVar.d + "_part_" + ahzyVar.c + "." + str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final File b(UUID uuid, ahzy ahzyVar) {
        return a(uuid, ahzyVar, "metadata");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final File c(UUID uuid) {
        uuid.getClass();
        File filesDir = this.f.getFilesDir();
        Objects.toString(uuid);
        File file = new File(filesDir, "attachment_restore/".concat(uuid.toString()));
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object d(UUID uuid, aiad aiadVar, fcxy fcxyVar) {
        if (aiadVar.c != 3) {
            throw new IllegalArgumentException("attachmentMetadata must contain field AttachmentMetadata");
        }
        Object objA = fdin.a(eicg.a(this.b), new ahuk(null, this, uuid, aiadVar), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Set set, fcxy fcxyVar) throws Throwable {
        ahun ahunVar;
        Duration durationOfDays;
        Instant instant;
        Iterator it;
        List list;
        if (fcxyVar instanceof ahun) {
            ahunVar = (ahun) fcxyVar;
            int i = ahunVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahunVar.e = i - Integer.MIN_VALUE;
            } else {
                ahunVar = new ahun(this, fcxyVar);
            }
        }
        Object obj = ahunVar.c;
        Object obj2 = fcyl.a;
        int i2 = ahunVar.e;
        if (i2 == 0) {
            fctl.b(obj);
            cogw cogwVar = this.d;
            fcsu fcsuVar = this.k;
            Instant instantF = cogwVar.f();
            Object objB = fcsuVar.b();
            objB.getClass();
            durationOfDays = Duration.ofDays(((Number) objB).longValue());
            ahunVar.a = set;
            ahunVar.b = instantF;
            ahunVar.f = durationOfDays;
            ahunVar.e = 1;
            Object objI = i(ahunVar);
            if (objI != obj2) {
                instant = instantF;
                obj = objI;
            }
            return obj2;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) ahunVar.b;
            list = (List) ahunVar.a;
            fctl.b(obj);
            while (it.hasNext()) {
                UUID uuid = ((ahto) it.next()).a;
                aiaf aiafVar = aiaf.AUTOMATICALLY_CLOSED_EXPIRED;
                ahunVar.a = list;
                ahunVar.b = it;
                ahunVar.f = null;
                ahunVar.e = 2;
                if (s(uuid, aiafVar, ahunVar) == obj2) {
                    return obj2;
                }
            }
            return ekfv.a(list);
        }
        Duration duration = ahunVar.f;
        Instant instant2 = (Instant) ahunVar.b;
        Set set2 = (Set) ahunVar.a;
        fctl.b(obj);
        durationOfDays = duration;
        set = set2;
        instant = instant2;
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : (Iterable) obj) {
            ahto ahtoVar = (ahto) obj3;
            instant.getClass();
            if (eooc.a(instant, ahtoVar.d).compareTo(durationOfDays) >= 0 && !set.contains(ahtoVar.c)) {
                arrayList.add(obj3);
            }
        }
        this.j.h("Marking %s expired active executions as closed", new Integer(arrayList.size()));
        it = arrayList.iterator();
        list = arrayList;
        while (it.hasNext()) {
        }
        return ekfv.a(list);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object f(UUID uuid, aiaf aiafVar, fcxy fcxyVar) {
        if (aiafVar.compareTo(aiaf.COMPLETE_SUCCESS) < 0) {
            throw new IllegalArgumentException(a.h(aiafVar, "status [", "] is not a completed status"));
        }
        Object objA = fdin.a(eicg.a(this.b), new ahuo(null, this, uuid, aiafVar), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(fcxy fcxyVar) throws Throwable {
        ahus ahusVar;
        if (fcxyVar instanceof ahus) {
            ahusVar = (ahus) fcxyVar;
            int i = ahusVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahusVar.c = i - Integer.MIN_VALUE;
            } else {
                ahusVar = new ahus(this, fcxyVar);
            }
        }
        Object objI = ahusVar.a;
        Object obj = fcyl.a;
        int i2 = ahusVar.c;
        boolean z = true;
        if (i2 == 0) {
            fctl.b(objI);
            ahusVar.c = 1;
            objI = i(ahusVar);
            if (objI == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objI);
        }
        Iterable iterable = (Iterable) objI;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            z = false;
        } else {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (((ahto) it.next()).b == aiba.D2D) {
                    break;
                }
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(fcxy fcxyVar) throws Throwable {
        ahut ahutVar;
        if (fcxyVar instanceof ahut) {
            ahutVar = (ahut) fcxyVar;
            int i = ahutVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahutVar.c = i - Integer.MIN_VALUE;
            } else {
                ahutVar = new ahut(this, fcxyVar);
            }
        }
        Object objA = ahutVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ahutVar.c;
        boolean z = true;
        if (i2 == 0) {
            fctl.b(objA);
            ahutVar.c = 1;
            objA = fdin.a(eicg.a(this.b), new ahvs(null, this), ahutVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        Iterable iterable = (Iterable) objA;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            z = false;
        } else {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (((ahto) it.next()).b == aiba.D2D) {
                    break;
                }
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object i(fcxy fcxyVar) {
        return fdin.a(eicg.a(this.b), new ahuu(null, this), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object j(fcxy fcxyVar) {
        return fdin.a(eicg.a(this.b), new ahux(null, this), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object k(fcxy fcxyVar) {
        return fdin.a(eicg.a(this.b), new ahva(null, this), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object l(fcxy fcxyVar) {
        return fdin.a(eicg.a(this.b), new ahvd(null, this), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(UUID uuid, fcxy fcxyVar) throws Throwable {
        ahvk ahvkVar;
        if (fcxyVar instanceof ahvk) {
            ahvkVar = (ahvk) fcxyVar;
            int i = ahvkVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahvkVar.c = i - Integer.MIN_VALUE;
            } else {
                ahvkVar = new ahvk(this, fcxyVar);
            }
        }
        Object objA = ahvkVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ahvkVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.b);
            ahvj ahvjVar = new ahvj(null, uuid);
            ahvkVar.c = 1;
            objA = fdin.a(fcyhVarA, ahvjVar, ahvkVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object n(UUID uuid, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.b), new ahvn(null, uuid), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object o(UUID uuid, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.b), new ahvr(null, this, uuid), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object p(fcxy fcxyVar) throws Throwable {
        ahvw ahvwVar;
        Duration durationOfDays;
        Instant instant;
        Iterator it;
        List list;
        if (fcxyVar instanceof ahvw) {
            ahvwVar = (ahvw) fcxyVar;
            int i = ahvwVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahvwVar.e = i - Integer.MIN_VALUE;
            } else {
                ahvwVar = new ahvw(this, fcxyVar);
            }
        }
        Object obj = ahvwVar.c;
        Object obj2 = fcyl.a;
        int i2 = ahvwVar.e;
        if (i2 == 0) {
            fctl.b(obj);
            cogw cogwVar = this.d;
            fcsu fcsuVar = this.l;
            Instant instantF = cogwVar.f();
            Object objB = fcsuVar.b();
            objB.getClass();
            durationOfDays = Duration.ofDays(((Number) objB).longValue());
            ahvwVar.a = instantF;
            ahvwVar.b = durationOfDays;
            ahvwVar.e = 1;
            Object objI = i(ahvwVar);
            if (objI != obj2) {
                instant = instantF;
                obj = objI;
            }
            return obj2;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) ahvwVar.b;
            list = (List) ahvwVar.a;
            fctl.b(obj);
            while (it.hasNext()) {
                UUID uuid = ((ahto) it.next()).a;
                aiaf aiafVar = aiaf.WAITING_FOR_APP_UPDATE_READY_FOR_REPROMPT;
                ahvwVar.a = list;
                ahvwVar.b = it;
                ahvwVar.e = 2;
                if (s(uuid, aiafVar, ahvwVar) == obj2) {
                    return obj2;
                }
            }
            return list;
        }
        durationOfDays = (Duration) ahvwVar.b;
        instant = (Instant) ahvwVar.a;
        fctl.b(obj);
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : (Iterable) obj) {
            ahto ahtoVar = (ahto) obj3;
            if (ahtoVar.c == aiaf.WAITING_ON_APP_UPDATE_INITIAL_PROMPT_SHOWN) {
                instant.getClass();
                if (eooc.a(instant, ahtoVar.h).compareTo(durationOfDays) >= 0) {
                    arrayList.add(obj3);
                }
            }
        }
        this.j.h("Marking %s executions with initial prompt shown as ready for reprompt", new Integer(arrayList.size()));
        it = arrayList.iterator();
        list = arrayList;
        while (it.hasNext()) {
        }
        return list;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object q(long j, fcxy fcxyVar) {
        Object objA = fdin.a(eicg.a(this.b), new ahvx(null, j), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ea, code lost:
    
        if (defpackage.fdin.a(r11, r4, r0) == r1) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object r(UUID uuid, aiba aibaVar, fcxy fcxyVar) throws Throwable {
        ahwb ahwbVar;
        if (fcxyVar instanceof ahwb) {
            ahwbVar = (ahwb) fcxyVar;
            int i = ahwbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahwbVar.c = i - Integer.MIN_VALUE;
            } else {
                ahwbVar = new ahwb(this, fcxyVar);
            }
        }
        Object objO = ahwbVar.a;
        Object obj = fcyl.a;
        int i2 = ahwbVar.c;
        if (i2 == 0) {
            fctl.b(objO);
            ahwbVar.d = uuid;
            ahwbVar.e = aibaVar;
            ahwbVar.c = 1;
            objO = o(uuid, ahwbVar);
            if (objO != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objO);
            return fctx.a;
        }
        aibaVar = ahwbVar.e;
        uuid = ahwbVar.d;
        fctl.b(objO);
        UUID uuid2 = uuid;
        aiba aibaVar2 = aibaVar;
        ahto ahtoVar = (ahto) objO;
        if (ahtoVar != null) {
            if (ahtoVar.c.compareTo(aiaf.COMPLETE_SUCCESS) < 0) {
                throw new IllegalArgumentException(a.h(uuid2, "active restore execution with sessionId [", "] already exists"));
            }
            throw new IllegalStateException(a.h(uuid2, "completed restore execution with sessionId [", "] already exists"));
        }
        aiaw aiawVar = (aiaw) aiay.a.createBuilder();
        aiawVar.getClass();
        DesugarCollections.unmodifiableMap(DesugarCollections.unmodifiableMap(((aiay) aiawVar.instance).b)).getClass();
        int i3 = fdcj.a;
        String strC = new fdbi(arjl.class).c();
        strC.getClass();
        boolean zA = ((arjl) this.m.b()).a();
        aiawVar.copyOnWrite();
        aiay aiayVar = (aiay) aiawVar.instance;
        evub evubVar = aiayVar.b;
        if (!evubVar.b) {
            aiayVar.b = evubVar.a();
        }
        aiayVar.b.put(strC, Boolean.valueOf(zA));
        evsn evsnVarBuild = aiawVar.build();
        evsnVarBuild.getClass();
        aiay aiayVar2 = (aiay) evsnVarBuild;
        fcyh fcyhVarA = eicg.a(this.b);
        ahwa ahwaVar = new ahwa(null, uuid2, aibaVar2, this, aiayVar2);
        ahwbVar.d = null;
        ahwbVar.e = null;
        ahwbVar.c = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object s(UUID uuid, aiaf aiafVar, fcxy fcxyVar) {
        Object objA = fdin.a(eicg.a(this.b), new ahwc(null, this, uuid, aiafVar), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void t(UUID uuid, aiaf aiafVar, fdap fdapVar) {
        if (!((arjl) this.m.b()).a()) {
            String[] strArr = btqy.a;
            btqv btqvVar = new btqv();
            btqvVar.ap("runUpdateExecutionStatus");
            btqvVar.c(aiafVar);
            btqvVar.d(this.d.f());
            ((btqv) fdapVar.invoke(btqvVar)).a(Optional.of(uuid));
            return;
        }
        synchronized (this) {
            String[] strArr2 = btqy.a;
            btqv btqvVar2 = new btqv();
            btqvVar2.ap("runUpdateExecutionStatus");
            btqvVar2.c(aiafVar);
            btqvVar2.d(this.d.f());
            ((btqv) fdapVar.invoke(btqvVar2)).a(Optional.of(uuid));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void u(final UUID uuid, final aiad aiadVar) {
        uuid.getClass();
        if (aiadVar.c != 2) {
            throw new IllegalArgumentException("databaseMetadata must contain field BackupDatabaseMetadata");
        }
        btqt btqtVarA = btqy.a();
        btqtVarA.A("setDatabaseFileMetadataSync");
        btqtVarA.c(new Function() { // from class: ahua
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                btqx btqxVar = (btqx) obj;
                btqxVar.b(Optional.of(uuid));
                return btqxVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        final btor btorVar = (btor) btqtVarA.b().l();
        if (btorVar == null) {
            throw new ahui(uuid);
        }
        if (!x(btorVar)) {
            throw new IllegalStateException(a.h(uuid, "restore execution [", "] already is not active"));
        }
        if (btorVar.m() != null) {
            throw new IllegalStateException(a.h(uuid, "restore execution [", "] already has database metadata"));
        }
        ((dqsn) this.c.b()).d("setDatabaseFileMetadataSync", new Runnable() { // from class: ahub
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                String[] strArr = btqy.a;
                btqv btqvVar = new btqv();
                btqvVar.ap("setDatabaseFileMetadataSync");
                aiad aiadVar2 = aiadVar;
                aiaa aiaaVar = aiadVar2.c == 2 ? (aiaa) aiadVar2.d : aiaa.a;
                if (aiaaVar == null) {
                    btqvVar.a.putNull("backup_database_metadata");
                } else {
                    btqvVar.a.put("backup_database_metadata", aiaaVar.toByteArray());
                }
                btor btorVar2 = btorVar;
                btqvVar.a(Optional.of(uuid));
                String[] strArr2 = btsn.a;
                btrh btrhVar = new btrh();
                btrhVar.f(btorVar2.k());
                btrhVar.c(aiadVar2);
                btrhVar.d(btsp.a);
                btrhVar.e(btso.a);
                btrhVar.b();
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public final void v(final UUID uuid, aiaf aiafVar) throws IOException {
        btqt btqtVarA = btqy.a();
        btqtVarA.A("updateExecutionStatusQuery");
        btqtVarA.c(new Function() { // from class: ahue
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                btqx btqxVar = (btqx) obj;
                btqxVar.b(Optional.of(uuid));
                return btqxVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        dqqj dqqjVarP = btqtVarA.b().p();
        try {
            if (((btpx) dqqjVarP).getCount() == 0) {
                throw new ahui(uuid);
            }
            fczl.a(dqqjVarP, null);
            t(uuid, aiafVar, new fdap() { // from class: ahtv
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    btqv btqvVar = (btqv) obj;
                    btqvVar.getClass();
                    return btqvVar;
                }
            });
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void w(final UUID uuid, final aiaf aiafVar) {
        uuid.getClass();
        aiafVar.getClass();
        ((dqsn) this.c.b()).d("updateExecutionStatusSync", new Runnable() { // from class: ahug
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                this.a.v(uuid, aiafVar);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object z(UUID uuid) {
        Instant instantF = this.d.f();
        String[] strArr = btqy.a;
        btqv btqvVar = new btqv();
        int iIntValue = btqy.c().intValue();
        int iIntValue2 = btqy.c().intValue();
        if (iIntValue2 < 60330) {
            dqru.x("last_attachment_request_timestamp", iIntValue2);
        }
        if (iIntValue >= 60330) {
            if (instantF == null) {
                btqvVar.a.putNull("last_attachment_request_timestamp");
            } else {
                btqvVar.a.put("last_attachment_request_timestamp", Long.valueOf(bart.a(instantF)));
            }
        }
        btqvVar.a(Optional.of(uuid));
        return fctx.a;
    }
}
