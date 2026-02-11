package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.R;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Objects;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class drnf implements droa {
    public static final ekrg a = ekrg.c("com/google/android/libraries/inputmethod/emoji/data/EmojiVariantDataProvider");
    public static final droh b;
    public static final ekgb c;
    public static final ekgb d;
    public static final ekgp e;
    private static volatile drnf l;
    public final AtomicReference f;
    public final AtomicReference g;
    public final AtomicReference h;
    public final AtomicReference i;
    public final AtomicReference j;
    public ListenableFuture k;
    private final Executor m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        drog drogVar = (drog) droh.a.createBuilder();
        droe droeVar = (droe) drof.a.createBuilder();
        droeVar.copyOnWrite();
        drof drofVar = (drof) droeVar.instance;
        drofVar.c = 0;
        drofVar.b = 1;
        drogVar.b((drof) droeVar.build());
        droe droeVar2 = (droe) drof.a.createBuilder();
        droeVar2.copyOnWrite();
        drof drofVar2 = (drof) droeVar2.instance;
        drofVar2.c = 0;
        drofVar2.b = 2;
        drogVar.b((drof) droeVar2.build());
        b = (droh) drogVar.build();
        Integer numValueOf = Integer.valueOf(R.raw.emoji_category_emotions);
        c = ekgb.s(numValueOf, Integer.valueOf(R.raw.emoji_category_people_gender_inclusive));
        d = ekgb.s(numValueOf, Integer.valueOf(R.raw.emoji_category_people));
        drog drogVar2 = (drog) droh.a.createBuilder();
        droe droeVar3 = (droe) drof.a.createBuilder();
        droeVar3.copyOnWrite();
        drof drofVar3 = (drof) droeVar3.instance;
        drofVar3.c = 1;
        drofVar3.b = 2;
        drogVar2.b((drof) droeVar3.build());
        droh drohVar = (droh) drogVar2.build();
        drog drogVar3 = (drog) droh.a.createBuilder();
        droe droeVar4 = (droe) drof.a.createBuilder();
        droeVar4.copyOnWrite();
        drof drofVar4 = (drof) droeVar4.instance;
        drofVar4.c = 3;
        drofVar4.b = 2;
        drogVar3.b((drof) droeVar4.build());
        droh drohVar2 = (droh) drogVar3.build();
        drog drogVar4 = (drog) droh.a.createBuilder();
        droe droeVar5 = (droe) drof.a.createBuilder();
        droeVar5.copyOnWrite();
        drof drofVar5 = (drof) droeVar5.instance;
        drofVar5.c = 2;
        drofVar5.b = 2;
        drogVar4.b((drof) droeVar5.build());
        e = ekgp.l("👯", ekgb.t(drohVar, drohVar2, (droh) drogVar4.build()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private drnf(Executor executor) {
        ekgp ekgpVar = ekoj.a;
        this.f = new AtomicReference(ekgpVar);
        this.g = new AtomicReference(ekgpVar);
        this.h = new AtomicReference(ekgpVar);
        ekdy ekdyVar = ekdy.a;
        this.i = new AtomicReference(ekdyVar);
        this.j = new AtomicReference(ekdyVar);
        this.m = executor;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static drnf e(final Context context) {
        drnf drnfVar;
        drnf drnfVar2 = l;
        if (drnfVar2 != null) {
            return drnfVar2;
        }
        synchronized (drnf.class) {
            drnfVar = l;
            if (drnfVar == null) {
                final drnf drnfVar3 = new drnf(drle.a().e);
                Callable callable = new Callable() { // from class: drnd
                    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    /* JADX DEBUG: Multi-variable search result rejected for r4v3, resolved type: E */
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.concurrent.Callable
                    public final Object call() throws IOException {
                        ekrg ekrgVar = drnf.a;
                        int i = ekgb.d;
                        ekfw ekfwVar = new ekfw();
                        boolean zB = drsl.b(drsl.instance.j);
                        Context context2 = context;
                        ekgb ekgbVar = zB ? drnf.c : drnf.d;
                        for (int i2 = 0; i2 < ((ekoe) ekgbVar).c; i2++) {
                            try {
                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context2.getResources().openRawResource(((Integer) ekgbVar.get(i2)).intValue()), StandardCharsets.UTF_8));
                                while (true) {
                                    try {
                                        String line = bufferedReader.readLine();
                                        if (line == null) {
                                            break;
                                        }
                                        List listI = ejxk.b(',').i(line);
                                        if (listI.size() > 1) {
                                            ekfwVar.h(ekgb.n(listI));
                                        }
                                    } finally {
                                    }
                                }
                                bufferedReader.close();
                            } catch (IOException e2) {
                                ((ekrd) ((ekrd) drnf.a.i()).h("com/google/android/libraries/inputmethod/emoji/data/EmojiVariantDataProvider", "loadVariantsMapsFromDisk", 295, "EmojiVariantDataProvider.java")).q("Failed to load emoji variation data.");
                                throw e2;
                            }
                        }
                        return ekfwVar.g();
                    }
                };
                Executor executor = drnfVar3.m;
                ListenableFuture listenableFutureF = eooq.f(eork.m(callable, executor), new ejvr() { // from class: drnc
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    /* JADX DEBUG: Multi-variable search result rejected for r10v1, resolved type: E */
                    /* JADX DEBUG: Multi-variable search result rejected for r9v0, resolved type: E */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:6:0x002d  */
                    /* JADX WARN: Removed duplicated region for block: B:75:0x02a4  */
                    /* JADX WARN: Removed duplicated region for block: B:93:0x02b6 A[SYNTHETIC] */
                    @Override // defpackage.ejvr
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object apply(Object obj) {
                        ekgb ekgbVar;
                        ekgc ekgcVar;
                        ekgi ekgiVar;
                        ekgb ekgbVar2;
                        ekgc ekgcVar2;
                        ekgi ekgiVar2;
                        boolean z;
                        droh drohVar;
                        int iA;
                        int iA2;
                        int iA3;
                        ekgb ekgbVar3 = (ekgb) obj;
                        ekgc ekgcVar3 = new ekgc();
                        ekgi ekgiVar3 = new ekgi();
                        ekgi ekgiVar4 = new ekgi();
                        ekgi ekgiVar5 = new ekgi();
                        int size = ekgbVar3.size();
                        int i = 0;
                        int i2 = 0;
                        while (i2 < size) {
                            ekgb ekgbVar4 = (ekgb) ekgbVar3.get(i2);
                            if (ekgbVar4.size() <= 1) {
                                ekgbVar = ekgbVar3;
                                ekgcVar = ekgcVar3;
                                ekgiVar = ekgiVar3;
                            } else {
                                String str = (String) ekgbVar4.get(i);
                                ekgb ekgbVarN = ekgb.n(ekgbVar4.subList(1, ekgbVar4.size()));
                                ekgcVar3.d(str, ekgbVarN);
                                int size2 = ekgbVar4.size();
                                drnz drnzVar = size2 != 4 ? size2 != 7 ? size2 != 19 ? size2 != 37 ? drnz.INDIVIDUAL_PREF : drnz.SKINTONE_AND_GENDER_DIRECTIONAL : drnz.SKINTONE_AND_GENDER : drnz.SKINTONE_ONLY : drnz.GENDER_ONLY;
                                ekgiVar3.i(str, drnzVar);
                                if (!Objects.equals(drnzVar, drnz.INDIVIDUAL_PREF)) {
                                    ekgi ekgiVar6 = new ekgi();
                                    int i3 = i;
                                    while (i3 < ekgbVarN.size()) {
                                        int i4 = i3 + 1;
                                        ekgb ekgbVar5 = (ekgb) drnf.e.get(str);
                                        if (ekgbVar5 == null || ekgbVar5.size() != ekgbVarN.size()) {
                                            int iOrdinal = drnzVar.ordinal();
                                            if (iOrdinal != 0) {
                                                ekgbVar2 = ekgbVar3;
                                                if (iOrdinal != 1) {
                                                    if (iOrdinal == 2) {
                                                        ekgcVar2 = ekgcVar3;
                                                        ekgiVar2 = ekgiVar3;
                                                        int i5 = (i3 / 6) + 1;
                                                        int i6 = i4 % 6;
                                                        int iA4 = droj.a(i6 != 0 ? i6 : 6);
                                                        if (iA4 == 0 || (iA = drno.a(i5)) == 0) {
                                                            ((ekrd) ((ekrd) drnf.a.i()).h("com/google/android/libraries/inputmethod/emoji/data/EmojiVariantDataProvider", "getModifierSetsForSkintoneAndGenderEmoji", 418, "EmojiVariantDataProvider.java")).q("getModifierSetsForSkintoneAndGenderEmoji(): modifier(s) not available.");
                                                            drohVar = null;
                                                        } else {
                                                            drog drogVar = (drog) droh.a.createBuilder();
                                                            drof drofVar = drof.a;
                                                            droe droeVar = (droe) drofVar.createBuilder();
                                                            droeVar.copyOnWrite();
                                                            drof drofVar2 = (drof) droeVar.instance;
                                                            drofVar2.c = Integer.valueOf(iA4 - 1);
                                                            drofVar2.b = 1;
                                                            drogVar.a(droeVar);
                                                            droe droeVar2 = (droe) drofVar.createBuilder();
                                                            droeVar2.copyOnWrite();
                                                            drof drofVar3 = (drof) droeVar2.instance;
                                                            drofVar3.c = Integer.valueOf(iA - 1);
                                                            drofVar3.b = 2;
                                                            drogVar.a(droeVar2);
                                                            drohVar = (droh) drogVar.build();
                                                        }
                                                    } else if (iOrdinal != 3) {
                                                        ekgcVar2 = ekgcVar3;
                                                        ekgiVar2 = ekgiVar3;
                                                        drohVar = null;
                                                        z = true;
                                                    } else {
                                                        int i7 = (i3 / 12) + 1;
                                                        int i8 = i4 % 6;
                                                        int i9 = i8 != 0 ? i8 : 6;
                                                        int i10 = ((i3 / 6) % 2) + 1;
                                                        int iA5 = droj.a(i9);
                                                        if (iA5 == 0 || (iA2 = drno.a(i7)) == 0 || (iA3 = drmv.a(i10)) == 0) {
                                                            ekgcVar2 = ekgcVar3;
                                                            ekgiVar2 = ekgiVar3;
                                                            ((ekrd) ((ekrd) drnf.a.i()).h("com/google/android/libraries/inputmethod/emoji/data/EmojiVariantDataProvider", "getModifierSetsForSkintoneAndGenderDirectionalEmoji", 462, "EmojiVariantDataProvider.java")).q("getModifierSetsForSkintoneAndGenderDirectionalEmoji(): modifier(s) not available.");
                                                            drohVar = null;
                                                        } else {
                                                            drog drogVar2 = (drog) droh.a.createBuilder();
                                                            drof drofVar4 = drof.a;
                                                            droe droeVar3 = (droe) drofVar4.createBuilder();
                                                            droeVar3.copyOnWrite();
                                                            ekgcVar2 = ekgcVar3;
                                                            drof drofVar5 = (drof) droeVar3.instance;
                                                            ekgiVar2 = ekgiVar3;
                                                            drofVar5.c = Integer.valueOf(iA5 - 1);
                                                            drofVar5.b = 1;
                                                            drogVar2.a(droeVar3);
                                                            droe droeVar4 = (droe) drofVar4.createBuilder();
                                                            droeVar4.copyOnWrite();
                                                            drof drofVar6 = (drof) droeVar4.instance;
                                                            drofVar6.c = Integer.valueOf(iA2 - 1);
                                                            drofVar6.b = 2;
                                                            drogVar2.a(droeVar4);
                                                            droe droeVar5 = (droe) drofVar4.createBuilder();
                                                            droeVar5.copyOnWrite();
                                                            drof drofVar7 = (drof) droeVar5.instance;
                                                            drofVar7.c = Integer.valueOf(iA3 - 1);
                                                            drofVar7.b = 3;
                                                            drogVar2.b((drof) droeVar5.build());
                                                            drohVar = (droh) drogVar2.build();
                                                        }
                                                    }
                                                } else {
                                                    ekgcVar2 = ekgcVar3;
                                                    ekgiVar2 = ekgiVar3;
                                                    int iA6 = drno.a(i4);
                                                    if (iA6 == 0) {
                                                        ((ekrd) ((ekrd) drnf.a.i()).h("com/google/android/libraries/inputmethod/emoji/data/EmojiVariantDataProvider", "getModifierSetsForGenderOnlyEmoji", 387, "EmojiVariantDataProvider.java")).q("getModifierSetsForGenderOnlyEmoji(): gender not available.");
                                                        drohVar = null;
                                                    } else {
                                                        drog drogVar3 = (drog) droh.a.createBuilder();
                                                        droe droeVar6 = (droe) drof.a.createBuilder();
                                                        droeVar6.copyOnWrite();
                                                        drof drofVar8 = (drof) droeVar6.instance;
                                                        drofVar8.c = Integer.valueOf(iA6 - 1);
                                                        drofVar8.b = 2;
                                                        drogVar3.a(droeVar6);
                                                        drohVar = (droh) drogVar3.build();
                                                    }
                                                }
                                                if (drohVar != null) {
                                                    ekgiVar4.i((String) ekgbVarN.get(i3), drohVar);
                                                    ekgiVar6.i(drohVar, (String) ekgbVarN.get(i3));
                                                }
                                                i3 = i4;
                                                ekgbVar3 = ekgbVar2;
                                                ekgcVar3 = ekgcVar2;
                                                ekgiVar3 = ekgiVar2;
                                            } else {
                                                ekgbVar2 = ekgbVar3;
                                                ekgcVar2 = ekgcVar3;
                                                ekgiVar2 = ekgiVar3;
                                                int iA7 = droj.a(i4);
                                                if (iA7 == 0) {
                                                    ((ekrd) ((ekrd) drnf.a.i()).h("com/google/android/libraries/inputmethod/emoji/data/EmojiVariantDataProvider", "getModifierSetsForSkintoneOnlyEmoji", 376, "EmojiVariantDataProvider.java")).q("getModifierSetsForSkintoneOnlyEmoji(): skintone not available.");
                                                    drohVar = null;
                                                } else {
                                                    drog drogVar4 = (drog) droh.a.createBuilder();
                                                    droe droeVar7 = (droe) drof.a.createBuilder();
                                                    droeVar7.copyOnWrite();
                                                    drof drofVar9 = (drof) droeVar7.instance;
                                                    drofVar9.c = Integer.valueOf(iA7 - 1);
                                                    z = true;
                                                    drofVar9.b = 1;
                                                    drogVar4.a(droeVar7);
                                                    drohVar = (droh) drogVar4.build();
                                                    if (drohVar != null) {
                                                    }
                                                    i3 = i4;
                                                    ekgbVar3 = ekgbVar2;
                                                    ekgcVar3 = ekgcVar2;
                                                    ekgiVar3 = ekgiVar2;
                                                }
                                            }
                                        } else {
                                            drohVar = (droh) ekgbVar5.get(i3);
                                            ekgbVar2 = ekgbVar3;
                                            ekgcVar2 = ekgcVar3;
                                            ekgiVar2 = ekgiVar3;
                                        }
                                        z = true;
                                        if (drohVar != null) {
                                        }
                                        i3 = i4;
                                        ekgbVar3 = ekgbVar2;
                                        ekgcVar3 = ekgcVar2;
                                        ekgiVar3 = ekgiVar2;
                                    }
                                    ekgbVar = ekgbVar3;
                                    ekgcVar = ekgcVar3;
                                    ekgiVar = ekgiVar3;
                                    ekgiVar5.i(str, new drnb(str, ekgiVar6.c()));
                                }
                            }
                            i2++;
                            ekgbVar3 = ekgbVar;
                            ekgcVar3 = ekgcVar;
                            ekgiVar3 = ekgiVar;
                            i = 0;
                        }
                        ekgc ekgcVar4 = ekgcVar3;
                        ekgi ekgiVar7 = ekgiVar3;
                        drnf drnfVar4 = this.a;
                        ekgd ekgdVarA = ekgcVar4.a();
                        drnfVar4.f.set(ekgiVar7.c());
                        drnfVar4.i.set(ekgdVarA);
                        ekgd ekgdVarA2 = ekgdVarA.b;
                        if (ekgdVarA2 == null) {
                            ekgc ekgcVar5 = new ekgc();
                            ekqg ekqgVarListIterator = ekgdVarA.u().listIterator();
                            while (ekqgVarListIterator.hasNext()) {
                                Map.Entry entry = (Map.Entry) ekqgVarListIterator.next();
                                ekgcVar5.b(entry.getValue(), entry.getKey());
                            }
                            ekgdVarA2 = ekgcVar5.a();
                            ekgdVarA2.b = ekgdVarA;
                            ekgdVarA.b = ekgdVarA2;
                        }
                        drnfVar4.j.set(ekgd.e(ekgdVarA2));
                        drnfVar4.h.set(ekgiVar4.c());
                        drnfVar4.g.set(ekgiVar5.c());
                        return null;
                    }
                }, executor);
                drnfVar3.k = listenableFutureF;
                eork.r(listenableFutureF, new drne(), executor);
                l = drnfVar3;
                drnfVar = drnfVar3;
            }
        }
        return drnfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final drnz a(String str) {
        return (drnz) ((ekgp) this.f.get()).get(d(str));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final droh b(String str) {
        return (droh) ((ekgp) this.h.get()).get(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.droa
    public final ekgb c(String str) {
        if (!drnl.a(this.k)) {
            int i = ekgb.d;
            return ekoe.a;
        }
        ekgb ekgbVarA = ((ekgd) this.i.get()).a(d(str));
        if (ekgbVarA != null) {
            return ekgbVarA;
        }
        int i2 = ekgb.d;
        return ekoe.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.droa
    public final String d(String str) {
        String str2;
        return (drnl.a(this.k) && (str2 = (String) ekis.m(((ekgd) this.j.get()).a(str), null)) != null) ? str2 : str;
    }
}
