package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import j$.time.Instant;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ebbh implements ehwh {
    private static final ekrg a = ekrg.c("com/google/android/libraries/privatetelemetry/mobalt/workers/uploader/LogUploader");
    private final boolean b;
    private final ebac c;
    private final eayh d;
    private final diep e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ebbh(boolean z, ebac ebacVar, eayh eayhVar, diep diepVar) {
        this.b = z;
        this.c = ebacVar;
        this.d = eayhVar;
        this.e = diepVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehwh
    public final ListenableFuture a() {
        eiju eijuVarA;
        if (!this.b) {
            return this.d.a(this.e.f());
        }
        ((ekrd) ((ekrd) a.h()).h("com/google/android/libraries/privatetelemetry/mobalt/workers/uploader/LogUploader", "sync", 41, "LogUploader.java")).q("Mobalt: enqueue sending logs to the Cobalt Server");
        final ebac ebacVar = this.c;
        if (ebacVar.f) {
            ((ekrd) ((ekrd) ebac.a.h()).h("com/google/android/libraries/privatetelemetry/mobalt/impl/MobaltPeriodicJobImpl", "generateAggregatedObservations", 129, "MobaltPeriodicJobImpl.java")).q("Mobalt: start sending logs to the Cobalt Server");
            ((ecoe) ebacVar.n.b.get()).a(Integer.valueOf(ebacVar.c), Integer.valueOf((int) ebacVar.d));
            final eiju eijuVarB = ebacVar.g.b(ebacVar.l.f());
            eijw eijwVarM = eijx.m(eijuVarB, ebacVar.m.a());
            eooy eooyVar = new eooy() { // from class: eazz
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX WARN: Removed duplicated region for block: B:59:0x01b9  */
                /* JADX WARN: Removed duplicated region for block: B:60:0x01bc  */
                @Override // defpackage.eooy
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final ListenableFuture a() {
                    final int i;
                    Instant instant = (Instant) eork.q(eijuVarB);
                    Optional optionalEmpty = Optional.empty();
                    ekrg ekrgVar = ebac.a;
                    String str = "com/google/android/libraries/privatetelemetry/mobalt/impl/MobaltPeriodicJobImpl";
                    String str2 = "saveObservations";
                    ((ekrd) ((ekrd) ekrgVar.h()).h("com/google/android/libraries/privatetelemetry/mobalt/impl/MobaltPeriodicJobImpl", "saveObservations", 215, "MobaltPeriodicJobImpl.java")).q("Mobalt: start observation generation");
                    final ebac ebacVar2 = ebacVar;
                    Instant instantOfEpochMilli = Instant.ofEpochMilli(ebacVar2.l.f().toEpochMilli());
                    Instant instantOfEpochMilli2 = Instant.ofEpochMilli(instant.toEpochMilli());
                    int i2 = ekgb.d;
                    ekfw ekfwVar = new ekfw();
                    ekfw ekfwVar2 = new ekfw();
                    Iterator it = ebacVar2.b.b.iterator();
                    while (it.hasNext()) {
                        ejqw ejqwVar = (ejqw) it.next();
                        for (ejrz ejrzVar : ejqwVar.c) {
                            for (ejrp ejrpVar : ejrzVar.c) {
                                Optional optional = optionalEmpty;
                                ejsa ejsaVar = ebacVar2.e;
                                int iA = ejsaVar.a();
                                ekrg ekrgVar2 = ekrgVar;
                                ejrj ejrjVar = ejrpVar.g;
                                if (ejrjVar == null) {
                                    ejrjVar = ejrj.a;
                                }
                                if (iA <= ejrjVar.b) {
                                    final int iA2 = ebbb.a(ejrpVar, instantOfEpochMilli) - 1;
                                    final int iA3 = ebbb.a(ejrpVar, instantOfEpochMilli2);
                                    ((ekrd) ((ekrd) ekrgVar2.h()).h(str, str2, 241, "MobaltPeriodicJobImpl.java")).J("Mobalt: generating observations for day index %s for metric: %s-%s-%s", Integer.valueOf(iA2), Integer.valueOf(ejqwVar.b), Integer.valueOf(ejrzVar.b), Integer.valueOf(ejrpVar.b));
                                    ekfw ekfwVar3 = new ekfw();
                                    Iterator it2 = ejrpVar.h.iterator();
                                    while (it2.hasNext()) {
                                        Instant instant2 = instantOfEpochMilli2;
                                        ejsi ejsiVar = (ejsi) it2.next();
                                        Iterator it3 = it2;
                                        ejsa ejsaVarB = ejsa.b(ejsiVar.q);
                                        if (ejsaVarB == null) {
                                            ejsaVarB = ejsa.UNRECOGNIZED;
                                        }
                                        Instant instant3 = instantOfEpochMilli;
                                        if (ejsaVarB == ejsa.RELEASE_STAGE_NOT_SET || ejsaVar.a() <= ejsiVar.q) {
                                            ekfw ekfwVar4 = ekfwVar2;
                                            Iterator it4 = it;
                                            ekfwVar3.h(Long.valueOf(ejsiVar.f));
                                            optional.isPresent();
                                            int i3 = ejqwVar.b;
                                            ekfw ekfwVar5 = ekfwVar3;
                                            int i4 = ejrzVar.b;
                                            final eaxo eaxoVar = new eaxo(i3, i4, ejrpVar.b, ejsiVar.f);
                                            int i5 = ejsiVar.g;
                                            int iA4 = ejsf.a(i5);
                                            if (iA4 != 0 && iA4 == 14) {
                                                int i6 = ejsiVar.l;
                                                int i7 = i6 != 0 ? i6 != 1 ? i6 != 7 ? i6 != 28 ? i6 != 30 ? 0 : 32 : 30 : 9 : 3 : 2;
                                                if (i7 == 0) {
                                                    i7 = 1;
                                                }
                                                int i8 = i7 - 2;
                                                if (i8 == 1) {
                                                    i = 1;
                                                    final eayv eayvVarA = ebacVar2.k.a(ejqwVar.b, ejrzVar.b, ejrpVar, ejsiVar);
                                                    eayh eayhVar = ebacVar2.g;
                                                    int iA5 = ejsw.a(ejsiVar.p);
                                                    final int i9 = iA5 != 0 ? 1 : iA5;
                                                    ekfwVar.h(eiju.g(eayhVar.c.d(new ecnz() { // from class: eaxv
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: E */
                                                        /* JADX WARN: Multi-variable type inference failed */
                                                        @Override // defpackage.ecnz
                                                        public final void a(ecoa ecoaVar) throws InterruptedException {
                                                            eayy eayyVar = eaxoVar;
                                                            int i10 = iA2;
                                                            int i11 = iA3;
                                                            int i12 = ekgb.d;
                                                            ekfw ekfwVar6 = new ekfw();
                                                            for (int iE = eayh.e(ecoaVar, eayyVar, i10, i11); iE <= i10; iE++) {
                                                                eayv eayvVar = eayvVarA;
                                                                int i13 = i9;
                                                                int i14 = (iE - i) + 1;
                                                                if (i14 < i11) {
                                                                    i14 = i11;
                                                                }
                                                                ecnw ecnwVar = new ecnw();
                                                                ecnwVar.b("SELECT aggregate.system_profile_hash, profile.system_profile, aggregate.event_vector, MIN(day_index) AS min_day_index, MAX(day_index) AS max_day_index FROM AggregateStore AS aggregate INNER JOIN SystemProfiles AS profile ON aggregate.system_profile_hash = profile.system_profile_hash");
                                                                ecnwVar.b(" WHERE customer_id = ?");
                                                                eaxo eaxoVar2 = (eaxo) eayyVar;
                                                                ecnwVar.c(Long.valueOf(eaxoVar2.a));
                                                                ecnwVar.b(" AND project_id = ?");
                                                                ecnwVar.c(Long.valueOf(eaxoVar2.b));
                                                                ecnwVar.b(" AND metric_id = ?");
                                                                ecnwVar.c(Long.valueOf(eaxoVar2.c));
                                                                ecnwVar.b(" AND report_id = ?");
                                                                ecnwVar.c(Long.valueOf(eaxoVar2.d));
                                                                ecnwVar.b(" AND day_index >= ?");
                                                                ecnwVar.c(Long.valueOf(i14));
                                                                ecnwVar.b(" AND day_index <= ?");
                                                                ecnwVar.c(Long.valueOf(iE));
                                                                ecnwVar.b(" GROUP BY aggregate.system_profile_hash, aggregate.event_vector");
                                                                ecnwVar.b(" ORDER BY aggregate.system_profile_hash, aggregate.event_vector");
                                                                ekgb ekgbVarD = eayh.d(ecoaVar, i13, ecnwVar.a());
                                                                ((ekrd) ((ekrd) eayh.a.h()).h("com/google/android/libraries/privatetelemetry/mobalt/db/DataService", "generateAtLeastOnceObservationsSync", 775, "DataService.java")).w("Mobalt: generating observations for day index %s for report: %s", iE, eayyVar.e());
                                                                ekfwVar6.j(eayvVar.a(iE, ekgbVarD));
                                                            }
                                                            ekgb ekgbVarG = ekfwVar6.g();
                                                            int i15 = ((ekoe) ekgbVarG).c;
                                                            for (int i16 = 0; i16 < i15; i16++) {
                                                                ecoaVar.c("ObservationStore", eayx.a((ebba) ekgbVarG.get(i16)), 1);
                                                            }
                                                            ecoaVar.g(eaza.b(eayyVar, i10));
                                                        }
                                                    })));
                                                } else {
                                                    if (i8 == 7) {
                                                        i = 7;
                                                    } else if (i8 == 28) {
                                                        i = 28;
                                                    } else if (i8 != 30) {
                                                        ((ekrd) ((ekrd) ekrgVar2.i()).h(str, "getAggregationWindowDays", 373, "MobaltPeriodicJobImpl.java")).t("Mobalt: missing local_aggregation_period for report %s", ejsiVar.e);
                                                        i = 1;
                                                    } else {
                                                        i = 30;
                                                    }
                                                    final eayv eayvVarA2 = ebacVar2.k.a(ejqwVar.b, ejrzVar.b, ejrpVar, ejsiVar);
                                                    eayh eayhVar2 = ebacVar2.g;
                                                    int iA52 = ejsw.a(ejsiVar.p);
                                                    if (iA52 != 0) {
                                                    }
                                                    ekfwVar.h(eiju.g(eayhVar2.c.d(new ecnz() { // from class: eaxv
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: E */
                                                        /* JADX WARN: Multi-variable type inference failed */
                                                        @Override // defpackage.ecnz
                                                        public final void a(ecoa ecoaVar) throws InterruptedException {
                                                            eayy eayyVar = eaxoVar;
                                                            int i10 = iA2;
                                                            int i11 = iA3;
                                                            int i12 = ekgb.d;
                                                            ekfw ekfwVar6 = new ekfw();
                                                            for (int iE = eayh.e(ecoaVar, eayyVar, i10, i11); iE <= i10; iE++) {
                                                                eayv eayvVar = eayvVarA2;
                                                                int i13 = i9;
                                                                int i14 = (iE - i) + 1;
                                                                if (i14 < i11) {
                                                                    i14 = i11;
                                                                }
                                                                ecnw ecnwVar = new ecnw();
                                                                ecnwVar.b("SELECT aggregate.system_profile_hash, profile.system_profile, aggregate.event_vector, MIN(day_index) AS min_day_index, MAX(day_index) AS max_day_index FROM AggregateStore AS aggregate INNER JOIN SystemProfiles AS profile ON aggregate.system_profile_hash = profile.system_profile_hash");
                                                                ecnwVar.b(" WHERE customer_id = ?");
                                                                eaxo eaxoVar2 = (eaxo) eayyVar;
                                                                ecnwVar.c(Long.valueOf(eaxoVar2.a));
                                                                ecnwVar.b(" AND project_id = ?");
                                                                ecnwVar.c(Long.valueOf(eaxoVar2.b));
                                                                ecnwVar.b(" AND metric_id = ?");
                                                                ecnwVar.c(Long.valueOf(eaxoVar2.c));
                                                                ecnwVar.b(" AND report_id = ?");
                                                                ecnwVar.c(Long.valueOf(eaxoVar2.d));
                                                                ecnwVar.b(" AND day_index >= ?");
                                                                ecnwVar.c(Long.valueOf(i14));
                                                                ecnwVar.b(" AND day_index <= ?");
                                                                ecnwVar.c(Long.valueOf(iE));
                                                                ecnwVar.b(" GROUP BY aggregate.system_profile_hash, aggregate.event_vector");
                                                                ecnwVar.b(" ORDER BY aggregate.system_profile_hash, aggregate.event_vector");
                                                                ekgb ekgbVarD = eayh.d(ecoaVar, i13, ecnwVar.a());
                                                                ((ekrd) ((ekrd) eayh.a.h()).h("com/google/android/libraries/privatetelemetry/mobalt/db/DataService", "generateAtLeastOnceObservationsSync", 775, "DataService.java")).w("Mobalt: generating observations for day index %s for report: %s", iE, eayyVar.e());
                                                                ekfwVar6.j(eayvVar.a(iE, ekgbVarD));
                                                            }
                                                            ekgb ekgbVarG = ekfwVar6.g();
                                                            int i15 = ((ekoe) ekgbVarG).c;
                                                            for (int i16 = 0; i16 < i15; i16++) {
                                                                ecoaVar.c("ObservationStore", eayx.a((ebba) ekgbVarG.get(i16)), 1);
                                                            }
                                                            ecoaVar.g(eaza.b(eayyVar, i10));
                                                        }
                                                    })));
                                                }
                                            } else {
                                                final int i10 = iA2;
                                                final int i11 = iA3;
                                                String str3 = str;
                                                int iA6 = ejsf.a(i5);
                                                if (iA6 != 0) {
                                                    String str4 = str2;
                                                    if (iA6 == 13) {
                                                        final eayv eayvVarA3 = ebacVar2.k.a(i3, i4, ejrpVar, ejsiVar);
                                                        ekfwVar.h(eiju.g(ebacVar2.g.c.d(new ecnz() { // from class: eaxr
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: E */
                                                            /* JADX WARN: Multi-variable type inference failed */
                                                            @Override // defpackage.ecnz
                                                            public final void a(ecoa ecoaVar) throws InterruptedException {
                                                                eayy eayyVar = eaxoVar;
                                                                int i12 = i10;
                                                                int i13 = ekgb.d;
                                                                ekfw ekfwVar6 = new ekfw();
                                                                for (int iE = eayh.e(ecoaVar, eayyVar, i12, i11); iE <= i12; iE++) {
                                                                    eayv eayvVar = eayvVarA3;
                                                                    ecnw ecnwVar = new ecnw();
                                                                    ecnwVar.b("SELECT aggregate.system_profile_hash, profile.system_profile, aggregate.event_vector, aggregate.aggregate_value");
                                                                    ecnwVar.b(" FROM AggregateStore AS aggregate INNER JOIN SystemProfiles AS profile");
                                                                    ecnwVar.b(" ON aggregate.system_profile_hash = profile.system_profile_hash");
                                                                    ecnwVar.b(" WHERE customer_id = ?");
                                                                    eaxo eaxoVar2 = (eaxo) eayyVar;
                                                                    ecnwVar.c(Long.valueOf(eaxoVar2.a));
                                                                    ecnwVar.b(" AND project_id = ?");
                                                                    ecnwVar.c(Long.valueOf(eaxoVar2.b));
                                                                    ecnwVar.b(" AND metric_id = ?");
                                                                    ecnwVar.c(Long.valueOf(eaxoVar2.c));
                                                                    ecnwVar.b(" AND report_id = ?");
                                                                    ecnwVar.c(Long.valueOf(eaxoVar2.d));
                                                                    ecnwVar.b(" AND day_index = ?");
                                                                    ecnwVar.c(Long.valueOf(iE));
                                                                    ecnwVar.b(" ORDER BY aggregate.system_profile_hash, aggregate.event_vector");
                                                                    ekgb ekgbVarD = eayh.d(ecoaVar, 5, ecnwVar.a());
                                                                    ((ekrd) ((ekrd) eayh.a.h()).h("com/google/android/libraries/privatetelemetry/mobalt/db/DataService", "generateCountObservationsSync", 684, "DataService.java")).w("Mobalt: generating observations for day index %s for report: %s", iE, eayyVar.e());
                                                                    ekfwVar6.j(eayvVar.a(iE, ekgbVarD));
                                                                }
                                                                ekgb ekgbVarG = ekfwVar6.g();
                                                                int i14 = ((ekoe) ekgbVarG).c;
                                                                for (int i15 = 0; i15 < i14; i15++) {
                                                                    ecoaVar.c("ObservationStore", eayx.a((ebba) ekgbVarG.get(i15)), 1);
                                                                }
                                                                ecoaVar.g(eaza.b(eayyVar, i12));
                                                            }
                                                        })));
                                                    }
                                                    iA2 = i10;
                                                    iA3 = i11;
                                                    str2 = str4;
                                                } else {
                                                    iA2 = i10;
                                                    iA3 = i11;
                                                }
                                                str = str3;
                                            }
                                            instantOfEpochMilli2 = instant2;
                                            it2 = it3;
                                            instantOfEpochMilli = instant3;
                                            it = it4;
                                            ekfwVar3 = ekfwVar5;
                                            ekfwVar2 = ekfwVar4;
                                        } else {
                                            instantOfEpochMilli2 = instant2;
                                            it2 = it3;
                                            instantOfEpochMilli = instant3;
                                        }
                                    }
                                    ekfw ekfwVar6 = ekfwVar2;
                                    ekfwVar6.h(new eaxm(ejrpVar.b, ekfwVar3.g()));
                                    ekfwVar2 = ekfwVar6;
                                    optionalEmpty = optional;
                                    ekrgVar = ekrgVar2;
                                    instantOfEpochMilli2 = instantOfEpochMilli2;
                                    instantOfEpochMilli = instantOfEpochMilli;
                                } else {
                                    optionalEmpty = optional;
                                    ekrgVar = ekrgVar2;
                                }
                            }
                        }
                    }
                    Instant instant4 = instantOfEpochMilli;
                    final ekfw ekfwVar7 = ekfwVar2;
                    final int iB = ebbb.b(instant4) - 32;
                    eiju eijuVarA2 = eijx.a(ekfwVar.g());
                    ejvr ejvrVar = new ejvr() { // from class: eazw
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj) {
                            ((ekrd) ((ekrd) ebac.a.h()).h("com/google/android/libraries/privatetelemetry/mobalt/impl/MobaltPeriodicJobImpl", "recordSaveSuccess", 348, "MobaltPeriodicJobImpl.java")).r("Mobalt: successfully generated observations for %s reports", ((List) obj).size());
                            return null;
                        }
                    };
                    ExecutorService executorService = ebacVar2.j;
                    return eijuVarA2.h(ejvrVar, executorService).i(new eooz() { // from class: eazx
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.eooz
                        public final ListenableFuture a(Object obj) {
                            ebac ebacVar3 = ebacVar2;
                            final ekgb ekgbVarG = ekfwVar7.g();
                            final int i12 = ebacVar3.c;
                            final int i13 = iB;
                            final long j = ebacVar3.d;
                            return eiju.g(ebacVar3.g.c.d(new ecnz() { // from class: eayd
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                /* JADX DEBUG: Multi-variable search result rejected for r10v0, resolved type: E */
                                /* JADX DEBUG: Multi-variable search result rejected for r5v2, resolved type: E */
                                /* JADX DEBUG: Multi-variable search result rejected for r7v4, resolved type: E */
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // defpackage.ecnz
                                public final void a(ecoa ecoaVar) throws InterruptedException {
                                    ecnt ecntVarA;
                                    int i14;
                                    ekrg ekrgVar3 = eayh.a;
                                    StringBuilder sb = new StringBuilder();
                                    ArrayList arrayList = new ArrayList();
                                    sb.append("day_index < ?");
                                    arrayList.add(String.valueOf(i13));
                                    ecoaVar.a(ecnu.a("AggregateStore", sb, arrayList));
                                    StringBuilder sb2 = new StringBuilder();
                                    ArrayList arrayList2 = new ArrayList();
                                    ekgb ekgbVar = ekgbVarG;
                                    if (ekgbVar.isEmpty() || Collection.EL.stream(ekgbVar).flatMap(new Function() { // from class: eayz
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Function
                                        /* renamed from: andThen */
                                        public final /* synthetic */ Function mo536andThen(Function function) {
                                            return Function$CC.$default$andThen(this, function);
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Function
                                        public final Object apply(Object obj2) {
                                            return Collection.EL.stream(((eayt) obj2).b());
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ Function compose(Function function) {
                                            return Function$CC.$default$compose(this, function);
                                        }
                                    }).findAny().isEmpty()) {
                                        ecntVarA = ecnu.a("Reports", sb2, arrayList2);
                                    } else {
                                        long j2 = j;
                                        int i15 = i12;
                                        sb2.append("customer_id != ? OR project_id != ? OR metric_id NOT IN (?");
                                        arrayList2.add(String.valueOf(i15));
                                        arrayList2.add(String.valueOf(j2));
                                        arrayList2.add(String.valueOf(((eayt) ekgbVar.get(0)).a()));
                                        int i16 = 1;
                                        while (true) {
                                            i14 = ((ekoe) ekgbVar).c;
                                            if (i16 >= i14) {
                                                break;
                                            }
                                            sb2.append(", ?");
                                            arrayList2.add(String.valueOf(((eayt) ekgbVar.get(i16)).a()));
                                            i16++;
                                        }
                                        sb2.append(")");
                                        for (int i17 = 0; i17 < i14; i17++) {
                                            eayt eaytVar = (eayt) ekgbVar.get(i17);
                                            sb2.append(" OR (metric_id = ?");
                                            arrayList2.add(String.valueOf(eaytVar.a()));
                                            if (!eaytVar.b().isEmpty()) {
                                                sb2.append(" AND report_id NOT IN (?");
                                                arrayList2.add(eaytVar.b().get(0).toString());
                                                for (int i18 = 1; i18 < ((ekoe) eaytVar.b()).c; i18++) {
                                                    sb2.append(", ?");
                                                    arrayList2.add(eaytVar.b().get(i18).toString());
                                                }
                                                sb2.append(")");
                                            }
                                            sb2.append(")");
                                        }
                                        ecntVarA = ecnu.a("Reports", sb2, arrayList2);
                                    }
                                    ecoaVar.a(ecntVarA);
                                    StringBuilder sb3 = new StringBuilder();
                                    ArrayList arrayList3 = new ArrayList();
                                    sb3.append("system_profile_hash NOT IN (SELECT DISTINCT system_profile_hash FROM AggregateStore)");
                                    ecoaVar.a(ecnu.a("SystemProfiles", sb3, arrayList3));
                                }
                            }));
                        }
                    }, executorService).e(Throwable.class, new ejvr() { // from class: eazt
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj) {
                            ((ekrd) ((ekrd) ((ekrd) ebac.a.i()).g((Throwable) obj)).h("com/google/android/libraries/privatetelemetry/mobalt/impl/MobaltPeriodicJobImpl", "recordSaveFailure", (char) 354, "MobaltPeriodicJobImpl.java")).q("Mobalt: one or more reports failed observation generation");
                            ebac ebacVar3 = ebacVar2;
                            ebacVar3.n.a(ebacVar3.c, (int) ebacVar3.d, "SAVE_ERROR");
                            return null;
                        }
                    }, executorService).i(new eooz() { // from class: eazy
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.eooz
                        public final ListenableFuture a(Object obj) {
                            return ebacVar2.g.c();
                        }
                    }, executorService).i(new eazu(ebacVar2), executorService).e(RuntimeException.class, new ejvr() { // from class: eazv
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj) {
                            ebac ebacVar3 = ebacVar2;
                            RuntimeException runtimeException = (RuntimeException) obj;
                            ebacVar3.n.a(ebacVar3.c, (int) ebacVar3.d, "UPLOAD_ERROR");
                            throw runtimeException;
                        }
                    }, executorService);
                }
            };
            ExecutorService executorService = ebacVar.j;
            eiju eijuVarB2 = eijwVarM.b(eooyVar, executorService);
            eijuVarB2.k(new ebab(ebacVar), executorService);
            eijuVarA = eijuVarB2;
        } else {
            eijuVarA = ebacVar.g.a(ebacVar.l.f());
        }
        egoc.d("com/google/android/libraries/privatetelemetry/mobalt/workers/uploader/LogUploader", "sync", 42, eijuVarA, "Mobalt: failure in enqueued sending logs to the Cobalt server", new Object[0]);
        return eorv.a;
    }
}
