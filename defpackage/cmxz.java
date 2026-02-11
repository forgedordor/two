package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.suggestions.SuggestionData;
import com.google.android.apps.messaging.shared.datamodel.data.suggestions.impl.SmartSuggestionItemSuggestionData;
import j$.util.Map;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cmxz implements cmyk {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/suggestions/SmartSuggestionsFilter");
    private final crba b;
    private final cmye c;
    private final cmya d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cmxz(crba crbaVar, cmye cmyeVar, cmya cmyaVar) {
        crbaVar.getClass();
        this.b = crbaVar;
        this.c = cmyeVar;
        this.d = cmyaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Type inference failed for r4v13. Raw type applied. Possible types: java.util.Iterator<E>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r5v3. Raw type applied. Possible types: java.util.Iterator<E>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r5v5. Raw type applied. Possible types: E */
    /* JADX DEBUG: Type inference failed for r6v10. Raw type applied. Possible types: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:38:0x00bc, B:20:0x0069], limit reached: 137 */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r11v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v6, types: [ekjo] */
    /* JADX WARN: Type inference failed for: r14v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v30, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x010d -> B:12:0x0042). Please report as a decompilation issue!!! */
    @Override // defpackage.cmyk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(List list, cmxw cmxwVar, int i, fcxy fcxyVar) throws Throwable {
        cmxy cmxyVar;
        List listA;
        ekmv ekmvVar;
        ekfw ekfwVar;
        Object objB;
        Iterator it;
        cmxy cmxyVar2;
        cmxw cmxwVar2;
        int i2;
        boolean z;
        int iIntValue;
        int size;
        if (fcxyVar instanceof cmxy) {
            cmxyVar = (cmxy) fcxyVar;
            int i3 = cmxyVar.g;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                cmxyVar.g = i3 - Integer.MIN_VALUE;
            } else {
                cmxyVar = new cmxy(this, fcxyVar);
            }
        }
        Object obj = cmxyVar.e;
        fcyl fcylVar = fcyl.a;
        int i4 = cmxyVar.g;
        if (i4 == 0) {
            fctl.b(obj);
            if (list.isEmpty()) {
                ((ekrd) a.g().h("com/google/android/apps/messaging/shared/suggestions/SmartSuggestionsFilter", "filter", 31, "SmartSuggestionsFilter.kt")).q("No suggestions to show");
                int i5 = ekgb.d;
                ekgb ekgbVar = ekoe.a;
                ekgbVar.getClass();
                return ekgbVar;
            }
            if (((Boolean) creq.a.e()).booleanValue()) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    SuggestionData suggestionData = (SuggestionData) it2.next();
                    suggestionData.getClass();
                    ezgi ezgiVar = ((SmartSuggestionItemSuggestionData) suggestionData).c;
                    if ((ezgiVar.b & 1) != 0) {
                        ezgg ezggVar = ezgiVar.e;
                        if (ezggVar == null) {
                            ezggVar = ezgg.b;
                        }
                        if (ezggVar.p != 0) {
                            arrayList.add(suggestionData);
                        }
                    }
                    arrayList2.add(suggestionData);
                }
                if (!arrayList.isEmpty() && !arrayList2.isEmpty()) {
                    listA = ekfv.a(fcva.ah(arrayList, arrayList2));
                }
                int i6 = ekgb.d;
                ekfw ekfwVar2 = new ekfw();
                ekmvVar = new ekmv(new EnumMap(craz.class), new ejxr() { // from class: cmxx
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return new ArrayList();
                    }
                });
                ekfwVar = ekfwVar2;
                objB = this.b.b();
                it = listA.iterator();
                cmxyVar2 = cmxyVar;
                cmxwVar2 = cmxwVar;
                i2 = i;
                if (!it.hasNext()) {
                }
            }
            listA = list;
            int i62 = ekgb.d;
            ekfw ekfwVar22 = new ekfw();
            ekmvVar = new ekmv(new EnumMap(craz.class), new ejxr() { // from class: cmxx
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejxr
                public final Object get() {
                    return new ArrayList();
                }
            });
            ekfwVar = ekfwVar22;
            objB = this.b.b();
            it = listA.iterator();
            cmxyVar2 = cmxyVar;
            cmxwVar2 = cmxwVar;
            i2 = i;
            if (!it.hasNext()) {
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ?? r4 = cmxyVar.d;
            ?? r9 = cmxyVar.c;
            objB = cmxyVar.b;
            ekmvVar = cmxyVar.i;
            ekfwVar = cmxyVar.h;
            int i7 = cmxyVar.j;
            ?? r14 = cmxyVar.a;
            fctl.b(obj);
            Iterator it3 = r9;
            cmxy cmxyVar3 = cmxyVar;
            i2 = i7;
            SuggestionData suggestionData2 = r4;
            cmxw cmxwVar3 = r14;
            ekfw ekfwVar3 = ekfwVar;
            ?? r12 = ekmvVar;
            ?? r11 = objB;
            Iterator it4 = it3;
            if (((Boolean) obj).booleanValue()) {
                ((ekrd) a.g().h("com/google/android/apps/messaging/shared/suggestions/SmartSuggestionsFilter", "filter", 72, "SmartSuggestionsFilter.kt")).t("Discarding unacceptable suggestion %s", suggestionData2.toString());
            } else {
                craz crazVarA = this.b.a(suggestionData2);
                boolean zContains = r11.contains(crazVarA);
                if (cmxwVar3.i()) {
                    if (zContains) {
                        ((ekrd) a.g().h("com/google/android/apps/messaging/shared/suggestions/SmartSuggestionsFilter", "filter", 59, "SmartSuggestionsFilter.kt")).t("Discarding unacceptable suggestion %s because it needs a tooltip", suggestionData2.toString());
                    }
                } else if (zContains) {
                    r12.t(crazVarA, suggestionData2);
                }
                ekfwVar3.h(suggestionData2);
            }
            cmxyVar2 = cmxyVar3;
            it = it4;
            objB = r11;
            ekmvVar = r12;
            ekfwVar = ekfwVar3;
            cmxwVar2 = cmxwVar3;
            if (!it.hasNext()) {
                SuggestionData suggestionData3 = (SuggestionData) it.next();
                cmye cmyeVar = this.c;
                cmxyVar2.a = cmxwVar2;
                cmxyVar2.j = i2;
                cmxyVar2.h = ekfwVar;
                cmxyVar2.i = ekmvVar;
                cmxyVar2.b = objB;
                cmxyVar2.c = it;
                cmxyVar2.d = suggestionData3;
                cmxyVar2.g = 1;
                Object objA = cmyeVar.a(suggestionData3, cmxwVar2, i2, cmxyVar2);
                if (objA == fcylVar) {
                    return fcylVar;
                }
                cmxwVar3 = cmxwVar2;
                obj = objA;
                it3 = it;
                cmxyVar3 = cmxyVar2;
                suggestionData2 = suggestionData3;
                ekfw ekfwVar32 = ekfwVar;
                ?? r122 = ekmvVar;
                ?? r112 = objB;
                Iterator it42 = it3;
                if (((Boolean) obj).booleanValue()) {
                }
                cmxyVar2 = cmxyVar3;
                it = it42;
                objB = r112;
                ekmvVar = r122;
                ekfwVar = ekfwVar32;
                cmxwVar2 = cmxwVar3;
                if (!it.hasNext()) {
                    cmya cmyaVar = this.d;
                    ekgb ekgbVarG = ekfwVar.g();
                    ekgbVarG.getClass();
                    ejxr ejxrVar = ((cmyc) cmyaVar).d.e;
                    if (((ekgb) ejxrVar.get()).isEmpty()) {
                        ekgb ekgbVar2 = cmyc.b;
                        ekgbVar2.getClass();
                        return ekgbVar2;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    ekqh it5 = ekgbVarG.iterator();
                    while (it5.hasNext()) {
                        ezan ezanVarB = bbfa.b((SuggestionData) it5.next());
                        linkedHashMap.put(ezanVarB, Integer.valueOf(((Number) Map.EL.getOrDefault(linkedHashMap, ezanVarB, 0)).intValue() + 1));
                        ezan ezanVarA = bbfa.a(ezanVarB);
                        int iOrdinal = ezanVarA.ordinal();
                        if (iOrdinal != 34) {
                            switch (iOrdinal) {
                            }
                        }
                        linkedHashMap.put(ezanVarA, Integer.valueOf(((Number) Map.EL.getOrDefault(linkedHashMap, ezanVarA, 0)).intValue() + 1));
                    }
                    Object obj2 = ejxrVar.get();
                    obj2.getClass();
                    Iterator it6 = ((List) obj2).iterator();
                    while (it6.hasNext()) {
                        ekgp ekgpVar = (ekgp) ((cmyh) it6.next()).a;
                        for (Map.Entry entry : ekgpVar.entrySet()) {
                            ezan ezanVar = (ezan) entry.getKey();
                            cmyb cmybVar = (cmyb) entry.getValue();
                            Object obj3 = linkedHashMap.get(ezanVar);
                            if (obj3 == null) {
                                obj3 = 0;
                            }
                            if (((Number) obj3).intValue() < cmybVar.a) {
                                break;
                            }
                        }
                        ekrg ekrgVar = cmyc.c;
                        ekrw ekrwVarE = ekrgVar.e();
                        ekrz ekrzVar = eksq.a;
                        ekrwVarE.X(ekrzVar, "SuggestionCombiner");
                        ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/suggestions/SuggestionCombinationProducerImpl$Companion", "getSuggestionsForCombination", 104, "SuggestionCombinationProducerImpl.kt")).r("#getSuggestionsForCombination: suggestions size=%s", ((ekoe) ekgbVarG).c);
                        ArrayList arrayList3 = new ArrayList();
                        boolean z2 = !ekgbVarG.isEmpty() && bbfa.b((SuggestionData) fcva.N(ekgbVarG)) == ezan.BARD;
                        for (Map.Entry entry2 : ekgpVar.entrySet()) {
                            ezan ezanVar2 = (ezan) entry2.getKey();
                            cmyb cmybVar2 = (cmyb) entry2.getValue();
                            ekrw ekrwVarE2 = ekrgVar.e();
                            ekrwVarE2.X(ekrzVar, "SuggestionCombiner");
                            ekrd ekrdVar = (ekrd) ekrwVarE2.h("com/google/android/apps/messaging/shared/suggestions/SuggestionCombinationProducerImpl$Companion", "getSuggestionsForCombination", 110, "SuggestionCombinationProducerImpl.kt");
                            String strName = ezanVar2.name();
                            Integer numValueOf = Integer.valueOf(cmybVar2.a);
                            int i8 = cmybVar2.b;
                            ekrg ekrgVar2 = ekrgVar;
                            ekrdVar.I("type=%s, min=%s, max=%s", strName, numValueOf, Integer.valueOf(i8));
                            ArrayList arrayList4 = new ArrayList();
                            ekqh it7 = ekgbVarG.iterator();
                            while (it7.hasNext()) {
                                Object next = it7.next();
                                ezan ezanVarB2 = bbfa.b((SuggestionData) next);
                                if (ezanVar2 == ezanVarB2 || bbfa.a(ezanVarB2) == ezanVar2) {
                                    arrayList4.add(next);
                                }
                            }
                            List listAm = fcva.am(arrayList4, i8);
                            if (((Boolean) ((cczi) crbf.at.get()).e()).booleanValue() && z2) {
                                z = true;
                                iIntValue = true != ((Boolean) ((cczi) crbf.as.get()).e()).booleanValue() ? 10 : 20;
                                size = arrayList3.size();
                            } else {
                                z = true;
                                iIntValue = ((Number) crbf.a.e()).intValue();
                                size = arrayList3.size();
                            }
                            int i9 = iIntValue - size;
                            if (i9 < 0) {
                                return ekfv.a(arrayList3);
                            }
                            arrayList3.addAll(listAm.subList(0, Math.min(i9, listAm.size())));
                            ekrgVar = ekrgVar2;
                        }
                        return ekfv.a(arrayList3);
                    }
                    ekgb ekgbVar3 = cmyc.b;
                    ekgbVar3.getClass();
                    return ekgbVar3;
                }
            }
        }
    }
}
