package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class peu {
    public Executor b;
    public pjs c;
    public boolean d;
    public boolean g;
    public fcyh h;
    private final fddy i;
    private final Context j;
    private final String k;
    private Executor m;
    public final List a = new ArrayList();
    private final List l = new ArrayList();
    private final pew n = new pew();
    public final Set e = new LinkedHashSet();
    private final Set o = new LinkedHashSet();
    private final List p = new ArrayList();
    public boolean f = true;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public peu(Context context, Class cls, String str) {
        this.i = fdab.c(cls);
        this.j = context;
        this.k = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x041c, code lost:
    
        throw new java.lang.IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final pex a() {
        pfb pfbVarC;
        pjt pjtVarA;
        pjt pjtVarA2;
        fcyh fcyhVarPlus;
        Executor executor = this.m;
        if (executor == null && this.b == null) {
            Executor executor2 = akj.b;
            this.b = executor2;
            this.m = executor2;
        } else if (executor != null && this.b == null) {
            this.b = executor;
        } else if (executor == null) {
            this.m = this.b;
        }
        Set set = this.o;
        Set set2 = this.e;
        if (!set.isEmpty()) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (set2.contains(Integer.valueOf(iIntValue))) {
                    throw new IllegalArgumentException(a.g(iIntValue, "Inconsistency detected. A Migration was supplied to addMigration() that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(). Start version is: "));
                }
            }
        }
        pjs pkjVar = this.c;
        if (pkjVar == null) {
            pkjVar = new pkj();
        }
        pjs pjsVar = pkjVar;
        Context context = this.j;
        String str = this.k;
        pew pewVar = this.n;
        List list = this.a;
        boolean z = this.d;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        int i = 2;
        if (activityManager != null && !activityManager.isLowRamDevice()) {
            i = 3;
        }
        Executor executor3 = this.m;
        if (executor3 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Executor executor4 = this.b;
        if (executor4 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        pdi pdiVar = new pdi(context, str, pjsVar, pewVar, list, z, i, executor3, executor4, this.f, this.g, set2, this.l, this.p, this.h);
        pdiVar.o = true;
        final pex pexVar = (pex) phz.a(fdab.a(this.i));
        pexVar.k = pdiVar.o;
        try {
            pfbVarC = pexVar.c();
        } catch (fcth unused) {
            pfbVarC = null;
        }
        pexVar.f = pfbVarC == null ? new pep(pdiVar, new fdap() { // from class: pet
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                pdi pdiVar2 = (pdi) obj;
                pdiVar2.getClass();
                return pexVar.d(pdiVar2);
            }
        }) : new pep(pdiVar, (pfa) pfbVarC);
        pexVar.g = pexVar.a();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set setH = pexVar.h();
        ArrayList arrayList = new ArrayList(fcva.p(setH, 10));
        Iterator it2 = setH.iterator();
        while (it2.hasNext()) {
            arrayList.add(fdab.c((Class) it2.next()));
        }
        Set setAv = fcva.av(arrayList);
        List list2 = pdiVar.m;
        int size = list2.size();
        boolean[] zArr = new boolean[size];
        Iterator it3 = setAv.iterator();
        while (true) {
            int i2 = -1;
            if (!it3.hasNext()) {
                int size2 = list2.size() - 1;
                if (size2 >= 0) {
                    while (true) {
                        int i3 = size2 - 1;
                        if (size2 >= size || !zArr[size2]) {
                            break;
                        }
                        if (i3 < 0) {
                            break;
                        }
                        size2 = i3;
                    }
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(fcwa.a(linkedHashMap.size()));
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    linkedHashMap2.put(fdab.a((fddy) entry.getKey()), entry.getValue());
                }
                for (phj phjVar : pexVar.v()) {
                    pew pewVar2 = pdiVar.d;
                    int i4 = phjVar.a;
                    int i5 = phjVar.b;
                    Integer numValueOf = Integer.valueOf(i4);
                    Map map = pewVar2.a;
                    if (map.containsKey(numValueOf)) {
                        Map map2 = (Map) map.get(numValueOf);
                        if (map2 == null) {
                            map2 = fcvp.a;
                        }
                        if (!map2.containsKey(Integer.valueOf(i5))) {
                        }
                    }
                    pewVar2.a(phjVar);
                }
                Set<Map.Entry> setEntrySet = pexVar.g().entrySet();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(setEntrySet, 10)), 16));
                for (Map.Entry entry2 : setEntrySet) {
                    Class cls = (Class) entry2.getKey();
                    List list3 = (List) entry2.getValue();
                    fddy fddyVarC = fdab.c(cls);
                    ArrayList arrayList2 = new ArrayList(fcva.p(list3, 10));
                    Iterator it4 = list3.iterator();
                    while (it4.hasNext()) {
                        arrayList2.add(fdab.c((Class) it4.next()));
                    }
                    fcti fctiVar = new fcti(fddyVarC, arrayList2);
                    linkedHashMap3.put(fctiVar.a, fctiVar.b);
                }
                List list4 = pdiVar.l;
                boolean[] zArr2 = new boolean[list4.size()];
                for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
                    fddy fddyVar = (fddy) entry3.getKey();
                    for (fddy fddyVar2 : (List) entry3.getValue()) {
                        int size3 = list4.size() - 1;
                        if (size3 >= 0) {
                            while (true) {
                                int i6 = size3 - 1;
                                if (fddyVar2.d(list4.get(size3))) {
                                    zArr2[size3] = true;
                                    break;
                                }
                                if (i6 < 0) {
                                    break;
                                }
                                size3 = i6;
                            }
                            size3 = -1;
                        } else {
                            size3 = -1;
                        }
                        if (size3 < 0) {
                            throw new IllegalArgumentException("A required type converter (" + fddyVar2.b() + ") for " + fddyVar.b() + " is missing in the database configuration.");
                        }
                        Object obj = list4.get(size3);
                        fddyVar2.getClass();
                        obj.getClass();
                        pexVar.j.put(fddyVar2, obj);
                    }
                }
                int size4 = list4.size() - 1;
                if (size4 >= 0) {
                    while (true) {
                        int i7 = size4 - 1;
                        if (!zArr2[size4]) {
                            throw new IllegalArgumentException("Unexpected type converter " + list4.get(size4) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                        }
                        if (i7 < 0) {
                            break;
                        }
                        size4 = i7;
                    }
                }
                fcyh fcyhVar = pdiVar.n;
                if (fcyhVar != null) {
                    fcyf fcyfVar = fcyhVar.get(fcya.k);
                    fcyfVar.getClass();
                    fdjq fdjqVar = (fdjq) fcyfVar;
                    pexVar.d = fdli.a(fdjqVar);
                    Executor executor5 = pexVar.d;
                    if (executor5 == null) {
                        fdbq.c("internalQueryExecutor");
                        executor5 = null;
                    }
                    pexVar.e = new pfr(executor5);
                    pexVar.b = fdjy.b(fcyhVar.plus(new fdmt((fdlr) fcyhVar.get(fdlr.c))));
                    if (pexVar.r()) {
                        fdjx fdjxVar = pexVar.b;
                        if (fdjxVar == null) {
                            fdbq.c("coroutineScope");
                            fdjxVar = null;
                        }
                        fcyhVarPlus = ((fdxz) fdjxVar).a.plus(fdjqVar.i(1));
                    } else {
                        fdjx fdjxVar2 = pexVar.b;
                        if (fdjxVar2 == null) {
                            fdbq.c("coroutineScope");
                            fdjxVar2 = null;
                        }
                        fcyhVarPlus = ((fdxz) fdjxVar2).a;
                    }
                    pexVar.c = fcyhVarPlus;
                } else {
                    pexVar.d = pdiVar.g;
                    pexVar.e = new pfr(pdiVar.h);
                    Executor executor6 = pexVar.d;
                    if (executor6 == null) {
                        fdbq.c("internalQueryExecutor");
                        executor6 = null;
                    }
                    pexVar.b = fdjy.b(fdli.b(executor6).plus(new fdmt(null)));
                    fdjx fdjxVar3 = pexVar.b;
                    if (fdjxVar3 == null) {
                        fdbq.c("coroutineScope");
                        fdjxVar3 = null;
                    }
                    Executor executor7 = pexVar.e;
                    if (executor7 == null) {
                        fdbq.c("internalTransactionExecutor");
                        executor7 = null;
                    }
                    pexVar.c = ((fdxz) fdjxVar3).a.plus(fdli.b(executor7));
                }
                pexVar.i = pdiVar.f;
                pep pepVar = pexVar.f;
                if (pepVar == null) {
                    fdbq.c("connectionManager");
                    pepVar = null;
                }
                pjt pjtVarC = pepVar.c();
                if (pjtVarC == null) {
                    pjtVarA = null;
                    break;
                }
                pjtVarA = pjtVarC;
                while (!(pjtVarA instanceof phl)) {
                    if (!(pjtVarA instanceof pdj)) {
                        pjtVarA = null;
                        break;
                    }
                    pjtVarA = ((pdj) pjtVarA).a();
                }
                if (((phl) pjtVarA) != null) {
                    throw null;
                }
                pep pepVar2 = pexVar.f;
                if (pepVar2 == null) {
                    fdbq.c("connectionManager");
                    pepVar2 = null;
                }
                pjt pjtVarC2 = pepVar2.c();
                if (pjtVarC2 == null) {
                    pjtVarA2 = null;
                    break;
                }
                pjtVarA2 = pjtVarC2;
                while (!(pjtVarA2 instanceof phk)) {
                    if (!(pjtVarA2 instanceof pdj)) {
                        pjtVarA2 = null;
                        break;
                    }
                    pjtVarA2 = ((pdj) pjtVarA2).a();
                }
                if (((phk) pjtVarA2) == null) {
                    return pexVar;
                }
                throw null;
            }
            fddy fddyVar3 = (fddy) it3.next();
            int size5 = list2.size() - 1;
            if (size5 >= 0) {
                while (true) {
                    int i8 = size5 - 1;
                    if (fddyVar3.d(list2.get(size5))) {
                        zArr[size5] = true;
                        i2 = size5;
                        break;
                    }
                    if (i8 < 0) {
                        break;
                    }
                    size5 = i8;
                }
            }
            if (i2 < 0) {
                throw new IllegalArgumentException("A required auto migration spec (" + fddyVar3.b() + ") is missing in the database configuration.");
            }
            linkedHashMap.put(fddyVar3, list2.get(i2));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(phj... phjVarArr) {
        int length;
        int i = 0;
        while (true) {
            length = phjVarArr.length;
            if (i >= length) {
                break;
            }
            phj phjVar = phjVarArr[0];
            Set set = this.o;
            set.add(Integer.valueOf(phjVar.a));
            set.add(Integer.valueOf(phjVar.b));
            i = 1;
        }
        pew pewVar = this.n;
        phj[] phjVarArr2 = (phj[]) Arrays.copyOf(phjVarArr, length);
        phjVarArr2.getClass();
        for (phj phjVar2 : phjVarArr2) {
            pewVar.a(phjVar2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() {
        this.f = true;
        this.g = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(fcyh fcyhVar) {
        fcyhVar.getClass();
        if (this.m != null || this.b != null) {
            throw new IllegalArgumentException("This builder has already been configured with an Executor. A RoomDatabase canonly be configured with either an Executor or a CoroutineContext.");
        }
        if (fcyhVar.get(fcya.k) == null) {
            throw new IllegalArgumentException("It is required that the coroutine context contain a dispatcher.");
        }
        this.h = fcyhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(Executor executor) {
        if (this.h != null) {
            throw new IllegalArgumentException("This builder has already been configured with a CoroutineContext. A RoomDatabasecan only be configured with either an Executor or a CoroutineContext.");
        }
        this.m = executor;
    }
}
