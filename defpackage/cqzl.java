package defpackage;

import android.os.Bundle;
import com.google.android.ims.rcsservice.businessinfo.BusinessInfoDatabaseConstants;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import com.google.knowledge.cerebra.sense.textclassifier.tclib.TextClassifierLib;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cqzl implements cqyy {
    private final cugg a;
    private final eosc b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cqzl(cugg cuggVar, eosc eoscVar) {
        this.a = cuggVar;
        this.b = eoscVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cqyy
    public final eiju a(final String str) {
        eiju eijuVarA = this.a.a();
        ejvr ejvrVar = new ejvr() { // from class: cqzi
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                final String str2 = str;
                return ((Optional) obj).map(new Function() { // from class: cqzk
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        TextClassifierLib textClassifierLib = (TextClassifierLib) obj2;
                        euke eukeVar = new euke();
                        int i = ekgb.d;
                        ekfw ekfwVar = new ekfw();
                        if (((Boolean) crao.b.e()).booleanValue()) {
                            ekfwVar.h("entity");
                        }
                        if (((Boolean) crao.c.e()).booleanValue()) {
                            ekfwVar.h("address");
                        }
                        if (((Boolean) crao.d.e()).booleanValue()) {
                            ekfwVar.h("contact");
                        }
                        if (((Boolean) crao.e.e()).booleanValue()) {
                            ekfwVar.h("datetime");
                            ekfwVar.h("date");
                        }
                        if (((Boolean) crao.f.e()).booleanValue()) {
                            ekfwVar.h("url");
                        }
                        if (((Boolean) crao.g.e()).booleanValue()) {
                            ekfwVar.h("email");
                        }
                        if (((Boolean) crao.h.e()).booleanValue()) {
                            ekfwVar.h("phone");
                        }
                        String str3 = str2;
                        eukeVar.b = ekfwVar.g();
                        eukeVar.b();
                        eukf eukfVarA = eukeVar.a();
                        eulo euloVar = new eulo(str3);
                        eukj eukjVar = eukj.RAW;
                        euloVar.a = eukfVarA;
                        return textClassifierLib.g(eujx.a(eukjVar, euloVar, null));
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
            }
        };
        eosc eoscVar = this.b;
        return eijuVarA.h(ejvrVar, eoscVar).h(new ejvr() { // from class: cqzj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                final String str2 = str;
                return (List) ((Optional) obj).map(new Function() { // from class: cqzg
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    /* JADX DEBUG: Multi-variable search result rejected for r15v2, resolved type: E */
                    /* JADX DEBUG: Multi-variable search result rejected for r19v6, resolved type: E */
                    /* JADX DEBUG: Multi-variable search result rejected for r8v5, resolved type: E */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
                    @Override // java.util.function.Function
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object apply(Object obj2) throws cqyl {
                        boolean z;
                        ekgb ekgbVarG;
                        Iterator it;
                        ekgp ekgpVar;
                        int i;
                        eulq eulqVar;
                        ekgb ekgbVar;
                        int i2;
                        ezcl ezclVar;
                        int i3;
                        Bundle bundleDeepCopy;
                        eult eultVar = (eult) obj2;
                        int i4 = ekgb.d;
                        ekfw ekfwVar = new ekfw();
                        ArrayList parcelableArrayList = eultVar.e.deepCopy().getParcelableArrayList("gms.textclassifier.text_link_extras");
                        int i5 = 1;
                        if (parcelableArrayList != null) {
                            z = parcelableArrayList.size() == eultVar.d.size();
                        }
                        ejwl.a(z);
                        ekgi ekgiVar = new ekgi();
                        List<eulq> list = eultVar.d;
                        int i6 = 0;
                        for (eulq eulqVar2 : list) {
                            if (parcelableArrayList != null) {
                                i3 = i6 + 1;
                                Bundle bundle = (Bundle) parcelableArrayList.get(i6);
                                bundle.getClass();
                                bundleDeepCopy = bundle.deepCopy();
                            } else {
                                i3 = i6;
                                bundleDeepCopy = Bundle.EMPTY;
                            }
                            ekgiVar.i(eulqVar2, bundleDeepCopy);
                            i6 = i3;
                        }
                        ekgp ekgpVarC = ekgiVar.c();
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            eulq eulqVar3 = (eulq) it2.next();
                            Bundle bundle2 = (Bundle) ekgpVarC.get(eulqVar3);
                            if (bundle2 != null) {
                                ArrayList parcelableArrayList2 = bundle2.getParcelableArrayList("gms.textclassifier.entities");
                                if (parcelableArrayList2 == null) {
                                    ekgbVarG = ekoe.a;
                                } else {
                                    ekfw ekfwVar2 = new ekfw();
                                    int size = parcelableArrayList2.size();
                                    for (int i7 = 0; i7 < size; i7++) {
                                        Bundle bundle3 = (Bundle) parcelableArrayList2.get(i7);
                                        euik euikVar = new euik();
                                        euikVar.a = bundle3.getString(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE);
                                        euikVar.b(bundle3.getFloat("conf"));
                                        euikVar.i = bundle3.getInt(ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME);
                                        euikVar.j = bundle3.getInt(ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_END_TIME);
                                        euikVar.h = bundle3.getBundle("extras");
                                        ekfwVar2.h(euikVar.a());
                                    }
                                    ekgbVarG = ekfwVar2.g();
                                }
                                int i8 = 0;
                                while (i8 < ((ekoe) ekgbVarG).c) {
                                    euix euixVar = (euix) ekgbVarG.get(i8);
                                    if (euixVar.b >= ((Double) crao.a.e()).doubleValue()) {
                                        int i9 = eulqVar3.b;
                                        int i10 = eulqVar3.c;
                                        ekfw ekfwVar3 = new ekfw();
                                        String str3 = euixVar.a;
                                        if (str3.equals("entity")) {
                                            euiw euiwVarA = euiw.a(euixVar);
                                            ArrayList<String> arrayList = new ArrayList(euiwVarA.c);
                                            String str4 = euiwVarA.b;
                                            String str5 = euiwVarA.a;
                                            for (String str6 : arrayList) {
                                                ezhf ezhfVar = (ezhf) ezhg.a.createBuilder();
                                                ezhfVar.copyOnWrite();
                                                ezhg ezhgVar = (ezhg) ezhfVar.instance;
                                                str6.getClass();
                                                ezhgVar.c = str6;
                                                if (str4 != null) {
                                                    ezhfVar.copyOnWrite();
                                                    ((ezhg) ezhfVar.instance).d = str4;
                                                }
                                                if (str5 != null) {
                                                    ezhfVar.copyOnWrite();
                                                    ezhg ezhgVar2 = (ezhg) ezhfVar.instance;
                                                    ezhgVar2.b |= i5;
                                                    ezhgVar2.e = str5;
                                                }
                                                ezdr ezdrVar = (ezdr) ezds.a.createBuilder();
                                                eyzy eyzyVar = eyzy.WEBREF_ANNOTATION;
                                                ezdrVar.copyOnWrite();
                                                ((ezds) ezdrVar.instance).e = eyzyVar.a();
                                                ezdrVar.copyOnWrite();
                                                ((ezds) ezdrVar.instance).h = i9;
                                                ezdrVar.copyOnWrite();
                                                ((ezds) ezdrVar.instance).i = i10;
                                                ezdrVar.copyOnWrite();
                                                ezds ezdsVar = (ezds) ezdrVar.instance;
                                                ezhg ezhgVar3 = (ezhg) ezhfVar.build();
                                                ezhgVar3.getClass();
                                                ezdsVar.d = ezhgVar3;
                                                ezdsVar.c = 9;
                                                ekfwVar3.h((ezds) ezdrVar.build());
                                                i5 = 1;
                                            }
                                            it = it2;
                                            ekgpVar = ekgpVarC;
                                            i = i5;
                                            eulqVar = eulqVar3;
                                            ekgbVar = ekgbVarG;
                                            i2 = i8;
                                        } else {
                                            String str7 = str2;
                                            if (str3.equals("address")) {
                                                ezgz ezgzVar = (ezgz) ezha.a.createBuilder();
                                                String strSubstring = str7.substring(i9, i10);
                                                ezgzVar.copyOnWrite();
                                                ezha ezhaVar = (ezha) ezgzVar.instance;
                                                strSubstring.getClass();
                                                ezhaVar.b = strSubstring;
                                                ezha ezhaVar2 = (ezha) ezgzVar.build();
                                                ezbc ezbcVar = (ezbc) ezbd.a.createBuilder();
                                                ezbcVar.copyOnWrite();
                                                ezbd ezbdVar = (ezbd) ezbcVar.instance;
                                                ezhaVar2.getClass();
                                                ezbdVar.f = ezhaVar2;
                                                ezbdVar.b |= 8;
                                                ezbd ezbdVar2 = (ezbd) ezbcVar.build();
                                                ezdr ezdrVar2 = (ezdr) ezds.a.createBuilder();
                                                eyzy eyzyVar2 = eyzy.ADDRESS_ANNOTATION;
                                                ezdrVar2.copyOnWrite();
                                                ((ezds) ezdrVar2.instance).e = eyzyVar2.a();
                                                ezdrVar2.copyOnWrite();
                                                ((ezds) ezdrVar2.instance).h = i9;
                                                ezdrVar2.copyOnWrite();
                                                ((ezds) ezdrVar2.instance).i = i10;
                                                ezdrVar2.copyOnWrite();
                                                ezds ezdsVar2 = (ezds) ezdrVar2.instance;
                                                ezbdVar2.getClass();
                                                ezdsVar2.d = ezbdVar2;
                                                ezdsVar2.c = 7;
                                                ekfwVar3.h((ezds) ezdrVar2.build());
                                                it = it2;
                                                ekgpVar = ekgpVarC;
                                            } else if (str3.equals("contact")) {
                                                euiw euiwVarA2 = euiw.a(euixVar);
                                                String str8 = euiwVarA2.o;
                                                String str9 = euiwVarA2.f;
                                                String str10 = euiwVarA2.g;
                                                String str11 = euiwVarA2.i;
                                                String str12 = euiwVarA2.k;
                                                String str13 = euiwVarA2.j;
                                                it = it2;
                                                ezbp ezbpVar = (ezbp) ezbq.a.createBuilder();
                                                if (str8 != null) {
                                                    ezbpVar.copyOnWrite();
                                                    ekgpVar = ekgpVarC;
                                                    ((ezbq) ezbpVar.instance).c = str8;
                                                } else {
                                                    ekgpVar = ekgpVarC;
                                                }
                                                if (str9 != null) {
                                                    ezbpVar.copyOnWrite();
                                                    ((ezbq) ezbpVar.instance).d = str9;
                                                }
                                                if (str10 != null) {
                                                    ezbpVar.copyOnWrite();
                                                    ((ezbq) ezbpVar.instance).e = str10;
                                                }
                                                if (str11 != null) {
                                                    ezbpVar.copyOnWrite();
                                                    ((ezbq) ezbpVar.instance).f = str11;
                                                }
                                                if (str12 != null) {
                                                    ezbpVar.copyOnWrite();
                                                    ((ezbq) ezbpVar.instance).h = str12;
                                                }
                                                if (str13 != null) {
                                                    ezbpVar.copyOnWrite();
                                                    ((ezbq) ezbpVar.instance).g = str13;
                                                }
                                                ezdr ezdrVar3 = (ezdr) ezds.a.createBuilder();
                                                eyzy eyzyVar3 = eyzy.CONTACT_ANNOTATION;
                                                ezdrVar3.copyOnWrite();
                                                ((ezds) ezdrVar3.instance).e = eyzyVar3.a();
                                                ezdrVar3.copyOnWrite();
                                                ((ezds) ezdrVar3.instance).h = i9;
                                                ezdrVar3.copyOnWrite();
                                                ((ezds) ezdrVar3.instance).i = i10;
                                                ezdrVar3.copyOnWrite();
                                                ezds ezdsVar3 = (ezds) ezdrVar3.instance;
                                                ezbq ezbqVar = (ezbq) ezbpVar.build();
                                                ezbqVar.getClass();
                                                ezdsVar3.d = ezbqVar;
                                                ezdsVar3.c = 6;
                                                ekfwVar3.h((ezds) ezdrVar3.build());
                                            } else {
                                                it = it2;
                                                ekgpVar = ekgpVarC;
                                                if (str3.equals("datetime") || str3.equals("date")) {
                                                    try {
                                                        ezbx ezbxVar = (ezbx) ezcl.a.createBuilder();
                                                        cqce cqceVar = cqzm.a;
                                                        StringBuilder sb = new StringBuilder("Entity:\n");
                                                        sb.append("granularity: ");
                                                        sb.append(euixVar.b());
                                                        sb.append("\n");
                                                        ekgb ekgbVarA = euixVar.a();
                                                        int i11 = 0;
                                                        for (int i12 = ((ekoe) ekgbVarA).c; i11 < i12; i12 = i12) {
                                                            eulqVar = eulqVar3;
                                                            try {
                                                                euin euinVar = (euin) ekgbVarA.get(i11);
                                                                ekgbVar = ekgbVarG;
                                                                i2 = i8;
                                                                try {
                                                                    sb.append("type: " + euinVar.a + "\nisRelative: " + euinVar.a() + "\nvalue: " + euinVar.b + "\nrelativeCount: " + euinVar.c);
                                                                    sb.append("\n--------------------------\n");
                                                                    i11++;
                                                                    ekgbVarG = ekgbVar;
                                                                    eulqVar3 = eulqVar;
                                                                    i8 = i2;
                                                                    euixVar = euixVar;
                                                                    ekgbVarA = ekgbVarA;
                                                                } catch (cqyl unused) {
                                                                    i = 1;
                                                                    cqbd cqbdVarC = cqzm.a.c();
                                                                    cqbdVarC.I("Could not create datetime annotation for : ".concat(String.valueOf(str7.substring(i9, i10))));
                                                                    cqbdVarC.r();
                                                                    ekfwVar.j(ekfwVar3.g());
                                                                    i8 = i2 + 1;
                                                                    i5 = i;
                                                                    ekgpVarC = ekgpVar;
                                                                    it2 = it;
                                                                    ekgbVarG = ekgbVar;
                                                                    eulqVar3 = eulqVar;
                                                                }
                                                            } catch (cqyl unused2) {
                                                                ekgbVar = ekgbVarG;
                                                                i2 = i8;
                                                                i = 1;
                                                                cqbd cqbdVarC2 = cqzm.a.c();
                                                                cqbdVarC2.I("Could not create datetime annotation for : ".concat(String.valueOf(str7.substring(i9, i10))));
                                                                cqbdVarC2.r();
                                                                ekfwVar.j(ekfwVar3.g());
                                                                i8 = i2 + 1;
                                                                i5 = i;
                                                                ekgpVarC = ekgpVar;
                                                                it2 = it;
                                                                ekgbVarG = ekgbVar;
                                                                eulqVar3 = eulqVar;
                                                            }
                                                        }
                                                        eulqVar = eulqVar3;
                                                        ekgbVar = ekgbVarG;
                                                        i2 = i8;
                                                        euix euixVar2 = euixVar;
                                                        sb.append("\n--------------------------\n");
                                                        cqceVar.m(sb.toString());
                                                        if (((Boolean) cqyz.c.e()).booleanValue()) {
                                                            int iA = euixVar2.b() != null ? cqzm.a(euixVar2.b()) : 2;
                                                            ezbxVar.copyOnWrite();
                                                            ((ezcl) ezbxVar.instance).c = ezca.a(iA);
                                                        } else {
                                                            int iA2 = cqzm.a(euixVar2.b());
                                                            ezbxVar.copyOnWrite();
                                                            ((ezcl) ezbxVar.instance).c = ezca.a(iA2);
                                                        }
                                                        ekgb ekgbVarA2 = euixVar2.a();
                                                        int i13 = ((ekoe) ekgbVarA2).c;
                                                        int i14 = -1;
                                                        char c = 3;
                                                        int i15 = -1;
                                                        for (int i16 = 0; i16 < i13; i16++) {
                                                            euin euinVar2 = (euin) ekgbVarA2.get(i16);
                                                            euil euilVar = euil.UNSPECIFIED;
                                                            euio euioVar = euio.UNKNOWN;
                                                            switch (euinVar2.a.ordinal()) {
                                                                case 1:
                                                                    if (euinVar2.a()) {
                                                                        throw new cqyl("Year is relative, but we don't handle relative years yet.");
                                                                    }
                                                                    if (((Boolean) cqyz.b.e()).booleanValue()) {
                                                                        i15 = euinVar2.b;
                                                                        break;
                                                                    } else {
                                                                        ezcj ezcjVar = (ezcj) ezck.a.createBuilder();
                                                                        int i17 = euinVar2.b;
                                                                        ezcjVar.copyOnWrite();
                                                                        ((ezck) ezcjVar.instance).b = i17;
                                                                        ezbxVar.copyOnWrite();
                                                                        ezcl ezclVar2 = (ezcl) ezbxVar.instance;
                                                                        ezck ezckVar = (ezck) ezcjVar.build();
                                                                        ezckVar.getClass();
                                                                        ezclVar2.d = ezckVar;
                                                                        ezclVar2.b |= 1;
                                                                        break;
                                                                    }
                                                                case 2:
                                                                    if (euinVar2.a()) {
                                                                        throw new cqyl("Month is relative, but we don't handle relative months yet.");
                                                                    }
                                                                    ezcf ezcfVar = (ezcf) ezcg.a.createBuilder();
                                                                    int i18 = euinVar2.b - 1;
                                                                    ezcfVar.copyOnWrite();
                                                                    ((ezcg) ezcfVar.instance).b = i18;
                                                                    ezbxVar.copyOnWrite();
                                                                    ezcl ezclVar3 = (ezcl) ezbxVar.instance;
                                                                    ezcg ezcgVar = (ezcg) ezcfVar.build();
                                                                    ezcgVar.getClass();
                                                                    ezclVar3.e = ezcgVar;
                                                                    ezclVar3.b |= 2;
                                                                    break;
                                                                case 4:
                                                                    ezby ezbyVar = (ezby) ezbz.a.createBuilder();
                                                                    int i19 = euinVar2.b;
                                                                    ezbyVar.copyOnWrite();
                                                                    ((ezbz) ezbyVar.instance).b = i19;
                                                                    ezbxVar.copyOnWrite();
                                                                    ezcl ezclVar4 = (ezcl) ezbxVar.instance;
                                                                    ezbz ezbzVar = (ezbz) ezbyVar.build();
                                                                    ezbzVar.getClass();
                                                                    ezclVar4.j = ezbzVar;
                                                                    ezclVar4.b |= 64;
                                                                    break;
                                                                case 5:
                                                                    if (euinVar2.a()) {
                                                                        ezby ezbyVar2 = (ezby) ezbz.a.createBuilder();
                                                                        int i20 = euinVar2.c;
                                                                        ezbyVar2.copyOnWrite();
                                                                        ((ezbz) ezbyVar2.instance).b = i20;
                                                                        ezbxVar.copyOnWrite();
                                                                        ezcl ezclVar5 = (ezcl) ezbxVar.instance;
                                                                        ezbz ezbzVar2 = (ezbz) ezbyVar2.build();
                                                                        ezbzVar2.getClass();
                                                                        ezclVar5.k = ezbzVar2;
                                                                        ezclVar5.b |= 128;
                                                                        break;
                                                                    } else {
                                                                        ezby ezbyVar3 = (ezby) ezbz.a.createBuilder();
                                                                        int i21 = euinVar2.b;
                                                                        ezbyVar3.copyOnWrite();
                                                                        ((ezbz) ezbyVar3.instance).b = i21;
                                                                        ezbxVar.copyOnWrite();
                                                                        ezcl ezclVar6 = (ezcl) ezbxVar.instance;
                                                                        ezbz ezbzVar3 = (ezbz) ezbyVar3.build();
                                                                        ezbzVar3.getClass();
                                                                        ezclVar6.f = ezbzVar3;
                                                                        ezclVar6.b |= 4;
                                                                        break;
                                                                    }
                                                                case 6:
                                                                    if (euinVar2.a()) {
                                                                        ezcb ezcbVar = (ezcb) ezcc.a.createBuilder();
                                                                        int i22 = euinVar2.c;
                                                                        ezcbVar.copyOnWrite();
                                                                        ((ezcc) ezcbVar.instance).b = i22;
                                                                        ezbxVar.copyOnWrite();
                                                                        ezcl ezclVar7 = (ezcl) ezbxVar.instance;
                                                                        ezcc ezccVar = (ezcc) ezcbVar.build();
                                                                        ezccVar.getClass();
                                                                        ezclVar7.l = ezccVar;
                                                                        ezclVar7.b |= 256;
                                                                    }
                                                                    if (i14 == -1) {
                                                                        i14 = euinVar2.b;
                                                                        break;
                                                                    } else {
                                                                        break;
                                                                    }
                                                                case 7:
                                                                    if (euinVar2.a()) {
                                                                        throw new cqyl("Minute is relative, but we don't handle relative dates yet.");
                                                                    }
                                                                    ezcd ezcdVar = (ezcd) ezce.a.createBuilder();
                                                                    int i23 = euinVar2.b;
                                                                    ezcdVar.copyOnWrite();
                                                                    ((ezce) ezcdVar.instance).b = i23;
                                                                    ezbxVar.copyOnWrite();
                                                                    ezcl ezclVar8 = (ezcl) ezbxVar.instance;
                                                                    ezce ezceVar = (ezce) ezcdVar.build();
                                                                    ezceVar.getClass();
                                                                    ezclVar8.h = ezceVar;
                                                                    ezclVar8.b |= 16;
                                                                    break;
                                                                case 8:
                                                                    if (euinVar2.a()) {
                                                                        throw new cqyl("Second is relative, but we don't handle relative dates yet.");
                                                                    }
                                                                    ezch ezchVar = (ezch) ezci.a.createBuilder();
                                                                    int i24 = euinVar2.b;
                                                                    ezchVar.copyOnWrite();
                                                                    ((ezci) ezchVar.instance).b = i24;
                                                                    ezbxVar.copyOnWrite();
                                                                    ezcl ezclVar9 = (ezcl) ezbxVar.instance;
                                                                    ezci ezciVar = (ezci) ezchVar.build();
                                                                    ezciVar.getClass();
                                                                    ezclVar9.i = ezciVar;
                                                                    ezclVar9.b |= 32;
                                                                    break;
                                                                case 9:
                                                                    int i25 = euinVar2.b;
                                                                    if (i25 == 0) {
                                                                        c = 1;
                                                                        break;
                                                                    } else if (i25 == 1) {
                                                                        c = 2;
                                                                        break;
                                                                    } else {
                                                                        break;
                                                                    }
                                                            }
                                                        }
                                                        if (i14 != -1) {
                                                            if (c != 3) {
                                                                if (i14 == 12) {
                                                                    i14 = 0;
                                                                }
                                                                if (c == 2) {
                                                                    i14 += 12;
                                                                }
                                                            }
                                                            ezcb ezcbVar2 = (ezcb) ezcc.a.createBuilder();
                                                            ezcbVar2.copyOnWrite();
                                                            ((ezcc) ezcbVar2.instance).b = i14;
                                                            ezbxVar.copyOnWrite();
                                                            ezcl ezclVar10 = (ezcl) ezbxVar.instance;
                                                            ezcc ezccVar2 = (ezcc) ezcbVar2.build();
                                                            ezccVar2.getClass();
                                                            ezclVar10.g = ezccVar2;
                                                            ezclVar10.b |= 8;
                                                        }
                                                        if (!((Boolean) cqyz.b.e()).booleanValue() || i15 == -1) {
                                                            i = 1;
                                                            ezcl ezclVar11 = (ezcl) ezbxVar.build();
                                                            ezdr ezdrVar4 = (ezdr) ezds.a.createBuilder();
                                                            eyzy eyzyVar4 = eyzy.DATETIME_ANNOTATION;
                                                            ezdrVar4.copyOnWrite();
                                                            ((ezds) ezdrVar4.instance).e = eyzyVar4.a();
                                                            ezdrVar4.copyOnWrite();
                                                            ((ezds) ezdrVar4.instance).h = i9;
                                                            ezdrVar4.copyOnWrite();
                                                            ((ezds) ezdrVar4.instance).i = i10;
                                                            ezdrVar4.copyOnWrite();
                                                            ezds ezdsVar4 = (ezds) ezdrVar4.instance;
                                                            ezclVar11.getClass();
                                                            ezdsVar4.d = ezclVar11;
                                                            ezdsVar4.c = 14;
                                                            ekfwVar3.h((ezds) ezdrVar4.build());
                                                        } else {
                                                            int i26 = ((ezcl) ezbxVar.instance).b;
                                                            try {
                                                                if ((i26 & 2) != 0 && (i26 & 4) == 0 && (i26 & 64) == 0 && (i26 & 128) == 0) {
                                                                    if (i15 > 2000 && i15 < 2032) {
                                                                        ezby ezbyVar4 = (ezby) ezbz.a.createBuilder();
                                                                        ezbyVar4.copyOnWrite();
                                                                        ((ezbz) ezbyVar4.instance).b = i15 - 2000;
                                                                        ezbxVar.copyOnWrite();
                                                                        ezcl ezclVar12 = (ezcl) ezbxVar.instance;
                                                                        ezbz ezbzVar4 = (ezbz) ezbyVar4.build();
                                                                        ezbzVar4.getClass();
                                                                        ezclVar12.f = ezbzVar4;
                                                                        ezclVar12.b |= 4;
                                                                    }
                                                                    i = 1;
                                                                    ezcl ezclVar112 = (ezcl) ezbxVar.build();
                                                                    ezdr ezdrVar42 = (ezdr) ezds.a.createBuilder();
                                                                    eyzy eyzyVar42 = eyzy.DATETIME_ANNOTATION;
                                                                    ezdrVar42.copyOnWrite();
                                                                    ((ezds) ezdrVar42.instance).e = eyzyVar42.a();
                                                                    ezdrVar42.copyOnWrite();
                                                                    ((ezds) ezdrVar42.instance).h = i9;
                                                                    ezdrVar42.copyOnWrite();
                                                                    ((ezds) ezdrVar42.instance).i = i10;
                                                                    ezdrVar42.copyOnWrite();
                                                                    ezds ezdsVar42 = (ezds) ezdrVar42.instance;
                                                                    ezclVar112.getClass();
                                                                    ezdsVar42.d = ezclVar112;
                                                                    ezdsVar42.c = 14;
                                                                    ekfwVar3.h((ezds) ezdrVar42.build());
                                                                }
                                                                ezclVar.b |= 1;
                                                                ezcl ezclVar1122 = (ezcl) ezbxVar.build();
                                                                ezdr ezdrVar422 = (ezdr) ezds.a.createBuilder();
                                                                eyzy eyzyVar422 = eyzy.DATETIME_ANNOTATION;
                                                                ezdrVar422.copyOnWrite();
                                                                ((ezds) ezdrVar422.instance).e = eyzyVar422.a();
                                                                ezdrVar422.copyOnWrite();
                                                                ((ezds) ezdrVar422.instance).h = i9;
                                                                ezdrVar422.copyOnWrite();
                                                                ((ezds) ezdrVar422.instance).i = i10;
                                                                ezdrVar422.copyOnWrite();
                                                                ezds ezdsVar422 = (ezds) ezdrVar422.instance;
                                                                ezclVar1122.getClass();
                                                                ezdsVar422.d = ezclVar1122;
                                                                ezdsVar422.c = 14;
                                                                ekfwVar3.h((ezds) ezdrVar422.build());
                                                            } catch (cqyl unused3) {
                                                                cqbd cqbdVarC22 = cqzm.a.c();
                                                                cqbdVarC22.I("Could not create datetime annotation for : ".concat(String.valueOf(str7.substring(i9, i10))));
                                                                cqbdVarC22.r();
                                                                ekfwVar.j(ekfwVar3.g());
                                                                i8 = i2 + 1;
                                                                i5 = i;
                                                                ekgpVarC = ekgpVar;
                                                                it2 = it;
                                                                ekgbVarG = ekgbVar;
                                                                eulqVar3 = eulqVar;
                                                            }
                                                            ezcj ezcjVar2 = (ezcj) ezck.a.createBuilder();
                                                            ezcjVar2.copyOnWrite();
                                                            ((ezck) ezcjVar2.instance).b = i15;
                                                            ezbxVar.copyOnWrite();
                                                            ezclVar = (ezcl) ezbxVar.instance;
                                                            ezck ezckVar2 = (ezck) ezcjVar2.build();
                                                            ezckVar2.getClass();
                                                            ezclVar.d = ezckVar2;
                                                            i = 1;
                                                        }
                                                    } catch (cqyl unused4) {
                                                        eulqVar = eulqVar3;
                                                    }
                                                } else if (str3.equals("url")) {
                                                    if (((Boolean) crao.f.e()).booleanValue() && csss.c(str7.substring(i9, i10))) {
                                                        ezdr ezdrVar5 = (ezdr) ezds.a.createBuilder();
                                                        eyzy eyzyVar5 = eyzy.ADDRESS_ANNOTATION;
                                                        ezdrVar5.copyOnWrite();
                                                        ((ezds) ezdrVar5.instance).e = eyzyVar5.a();
                                                        ezdrVar5.copyOnWrite();
                                                        ((ezds) ezdrVar5.instance).h = i9;
                                                        ezdrVar5.copyOnWrite();
                                                        ((ezds) ezdrVar5.instance).i = i10;
                                                        ezbc ezbcVar2 = (ezbc) ezbd.a.createBuilder();
                                                        ezes ezesVar = (ezes) ezet.a.createBuilder();
                                                        String strSubstring2 = str7.substring(i9, i10);
                                                        ezesVar.copyOnWrite();
                                                        ezet ezetVar = (ezet) ezesVar.instance;
                                                        strSubstring2.getClass();
                                                        ezetVar.f = strSubstring2;
                                                        ezbcVar2.copyOnWrite();
                                                        ezbd ezbdVar3 = (ezbd) ezbcVar2.instance;
                                                        ezet ezetVar2 = (ezet) ezesVar.build();
                                                        ezetVar2.getClass();
                                                        ezbdVar3.e = ezetVar2;
                                                        ezbdVar3.b |= 4;
                                                        ezdrVar5.copyOnWrite();
                                                        ezds ezdsVar5 = (ezds) ezdrVar5.instance;
                                                        ezbd ezbdVar4 = (ezbd) ezbcVar2.build();
                                                        ezbdVar4.getClass();
                                                        ezdsVar5.d = ezbdVar4;
                                                        ezdsVar5.c = 7;
                                                        ekfwVar3.h((ezds) ezdrVar5.build());
                                                    }
                                                } else if (((Boolean) crao.g.e()).booleanValue() && str3.equals("email")) {
                                                    ezdr ezdrVar6 = (ezdr) ezds.a.createBuilder();
                                                    eyzy eyzyVar6 = eyzy.EMAIL_ANNOTATION;
                                                    ezdrVar6.copyOnWrite();
                                                    ((ezds) ezdrVar6.instance).e = eyzyVar6.a();
                                                    ezdrVar6.copyOnWrite();
                                                    ((ezds) ezdrVar6.instance).h = i9;
                                                    ezdrVar6.copyOnWrite();
                                                    ((ezds) ezdrVar6.instance).i = i10;
                                                    ezco ezcoVar = (ezco) ezcp.a.createBuilder();
                                                    String strSubstring3 = str7.substring(i9, i10);
                                                    ezcoVar.copyOnWrite();
                                                    ezcp ezcpVar = (ezcp) ezcoVar.instance;
                                                    strSubstring3.getClass();
                                                    ezcpVar.b = strSubstring3;
                                                    ezdrVar6.copyOnWrite();
                                                    ezds ezdsVar6 = (ezds) ezdrVar6.instance;
                                                    ezcp ezcpVar2 = (ezcp) ezcoVar.build();
                                                    ezcpVar2.getClass();
                                                    ezdsVar6.d = ezcpVar2;
                                                    ezdsVar6.c = 18;
                                                    ekfwVar3.h((ezds) ezdrVar6.build());
                                                } else if (((Boolean) crao.h.e()).booleanValue() && str3.equals("phone")) {
                                                    ezdr ezdrVar7 = (ezdr) ezds.a.createBuilder();
                                                    eyzy eyzyVar7 = eyzy.PHONE_ANNOTATION;
                                                    ezdrVar7.copyOnWrite();
                                                    ((ezds) ezdrVar7.instance).e = eyzyVar7.a();
                                                    ezdrVar7.copyOnWrite();
                                                    ((ezds) ezdrVar7.instance).h = i9;
                                                    ezdrVar7.copyOnWrite();
                                                    ((ezds) ezdrVar7.instance).i = i10;
                                                    ezeo ezeoVar = (ezeo) ezep.a.createBuilder();
                                                    String strSubstring4 = str7.substring(i9, i10);
                                                    ezeoVar.copyOnWrite();
                                                    ezep ezepVar = (ezep) ezeoVar.instance;
                                                    strSubstring4.getClass();
                                                    ezepVar.b = strSubstring4;
                                                    ezdrVar7.copyOnWrite();
                                                    ezds ezdsVar7 = (ezds) ezdrVar7.instance;
                                                    ezep ezepVar2 = (ezep) ezeoVar.build();
                                                    ezepVar2.getClass();
                                                    ezdsVar7.d = ezepVar2;
                                                    ezdsVar7.c = 19;
                                                    ekfwVar3.h((ezds) ezdrVar7.build());
                                                } else {
                                                    cqbd cqbdVarC3 = cqzm.a.c();
                                                    cqbdVarC3.I("Found unsupported entity type: ".concat(str3));
                                                    cqbdVarC3.r();
                                                }
                                            }
                                            eulqVar = eulqVar3;
                                            ekgbVar = ekgbVarG;
                                            i2 = i8;
                                            i = 1;
                                        }
                                        ekfwVar.j(ekfwVar3.g());
                                    } else {
                                        it = it2;
                                        ekgpVar = ekgpVarC;
                                        i = i5;
                                        eulqVar = eulqVar3;
                                        ekgbVar = ekgbVarG;
                                        i2 = i8;
                                    }
                                    i8 = i2 + 1;
                                    i5 = i;
                                    ekgpVarC = ekgpVar;
                                    it2 = it;
                                    ekgbVarG = ekgbVar;
                                    eulqVar3 = eulqVar;
                                }
                            }
                        }
                        return ekfwVar.g();
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }).orElseGet(new Supplier() { // from class: cqzh
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        int i = ekgb.d;
                        return ekoe.a;
                    }
                });
            }
        }, eoscVar);
    }
}
