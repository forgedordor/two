package defpackage;

import android.content.Context;
import androidx.car.app.navigation.model.Maneuver;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.datamodel.data.suggestions.SuggestionData;
import com.google.android.apps.messaging.shared.datamodel.data.suggestions.impl.SmartSuggestionItemSuggestionData;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class alcy extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ aldf d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public alcy(aldf aldfVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = aldfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((alcy) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v9, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r4v23, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004b, code lost:
    
        if (r12 == r0) goto L88;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        alcx alcxVar;
        cmyk cmykVar;
        alff bbdzVar;
        Long lValueOf;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        if (i == 0) {
            fctl.b(obj);
            aldf aldfVar = this.d;
            alcx alcxVar2 = new alcx(aldfVar);
            cmyk cmykVar2 = aldfVar.k;
            cmyk cmykVar3 = cmykVar2;
            if (cmykVar2 == null) {
                cmykVar3 = aldfVar.c;
            }
            crjd crjdVar = (crjd) aldfVar.e.b();
            BugleConversationId bugleConversationId = aldfVar.g;
            this.a = alcxVar2;
            this.b = cmykVar3;
            this.c = 1;
            obj = crjdVar.a(bugleConversationId.a, null, null, this);
            cmykVar = cmykVar3;
            alcxVar = alcxVar2;
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            aldf aldfVar2 = this.d;
            ((crif) aldfVar2.f.b()).o((ekgb) obj, ezai.SHOWN);
            ArrayList arrayList = new ArrayList();
            for (SuggestionData suggestionData : (Iterable) obj) {
                suggestionData.getClass();
                Context context = aldfVar2.a;
                SmartSuggestionItemSuggestionData smartSuggestionItemSuggestionData = (SmartSuggestionItemSuggestionData) suggestionData;
                switch (smartSuggestionItemSuggestionData.l().ordinal()) {
                    case 0:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 14:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 35:
                    case 40:
                        bbdzVar = null;
                        break;
                    case 1:
                    case 2:
                    case 15:
                    case 16:
                        bbdzVar = new bbdz(smartSuggestionItemSuggestionData);
                        break;
                    case 3:
                        bbdzVar = new bbdx(smartSuggestionItemSuggestionData.a, alfd.c);
                        break;
                    case 5:
                        bbdzVar = new bbea(smartSuggestionItemSuggestionData);
                        break;
                    case 9:
                        bbdzVar = new bbdx(smartSuggestionItemSuggestionData.a, alfd.q);
                        break;
                    case 11:
                        bbdzVar = new bbdx(smartSuggestionItemSuggestionData.a, alfd.r);
                        break;
                    case 12:
                        bbdzVar = new bbeb(smartSuggestionItemSuggestionData);
                        break;
                    case 13:
                        bbdzVar = new bbdx(smartSuggestionItemSuggestionData.a, alfd.j);
                        break;
                    case 22:
                        bbdzVar = new bbec(smartSuggestionItemSuggestionData);
                        break;
                    case 23:
                        ezgi ezgiVar = smartSuggestionItemSuggestionData.c;
                        ezbn ezbnVar = ezgiVar.c == 19 ? (ezbn) ezgiVar.d : ezbn.a;
                        ezbnVar.getClass();
                        ezpz ezpzVarA = eykd.a(ezbnVar);
                        if (ezpzVarA != null) {
                            Calendar calendar = Calendar.getInstance();
                            calendar.getClass();
                            int i2 = 0;
                            calendar.set(13, 0);
                            calendar.set(14, 0);
                            int i3 = ezpzVarA.b;
                            boolean z = (i3 & 2) != 0;
                            int i4 = i3 & 1;
                            if (z) {
                                if (i4 != 0) {
                                    eyaz eyazVar = ezpzVarA.c;
                                    if (eyazVar == null) {
                                        eyazVar = eyaz.a;
                                    }
                                    eyazVar.getClass();
                                    bbej.a(calendar, eyazVar);
                                    eybm eybmVar = ezpzVarA.d;
                                    if (eybmVar == null) {
                                        eybmVar = eybm.a;
                                    }
                                    eybmVar.getClass();
                                    bbej.b(calendar, eybmVar);
                                }
                                lValueOf = Long.valueOf(calendar.getTimeInMillis());
                            } else {
                                i2 = i4;
                            }
                            if (z) {
                                eybm eybmVar2 = ezpzVarA.d;
                                if (eybmVar2 == null) {
                                    eybmVar2 = eybm.a;
                                }
                                eybmVar2.getClass();
                                bbej.b(calendar, eybmVar2);
                            } else if (i2 != 0) {
                                calendar.clear();
                                eyaz eyazVar2 = ezpzVarA.c;
                                if (eyazVar2 == null) {
                                    eyazVar2 = eyaz.a;
                                }
                                eyazVar2.getClass();
                                bbej.a(calendar, eyazVar2);
                            }
                            lValueOf = Long.valueOf(calendar.getTimeInMillis());
                        } else {
                            lValueOf = null;
                        }
                        bbdzVar = new bbed(smartSuggestionItemSuggestionData, lValueOf, context);
                        break;
                    case 34:
                        if (((Boolean) ((cczi) crbf.as.get()).e()).booleanValue()) {
                            bbdzVar = new bbef(smartSuggestionItemSuggestionData);
                            break;
                        } else {
                            bbdzVar = new bbeg(smartSuggestionItemSuggestionData);
                            break;
                        }
                    case 36:
                        bbdzVar = new bbeh(smartSuggestionItemSuggestionData);
                        break;
                    case 37:
                        bbdzVar = new bbei(smartSuggestionItemSuggestionData);
                        break;
                    case 38:
                        String str = smartSuggestionItemSuggestionData.a;
                        ezgi ezgiVar2 = smartSuggestionItemSuggestionData.c;
                        int iA = ezek.a((ezgiVar2.c == 31 ? (ezel) ezgiVar2.d : ezel.a).b);
                        bbdzVar = new bbdx(str, (iA != 0 && iA == 4) ? alfd.n : alfd.o);
                        break;
                    case Maneuver.TYPE_DESTINATION /* 39 */:
                        bbdzVar = new bbdx(smartSuggestionItemSuggestionData.a, alfd.p);
                        break;
                    default:
                        throw new fctg();
                }
                if (bbdzVar != null) {
                    arrayList.add(bbdzVar);
                }
            }
            return ekfv.a(arrayList);
        }
        Object obj2 = this.b;
        Object obj3 = this.a;
        fctl.b(obj);
        cmykVar = obj2;
        alcxVar = obj3;
        this.a = null;
        this.b = null;
        this.c = 2;
        obj = cmykVar.a((List) obj, alcxVar, 1, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new alcy(this.d, fcxyVar);
    }
}
