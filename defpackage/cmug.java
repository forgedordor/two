package defpackage;

import android.text.TextUtils;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cmug {
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/sms/config/HiddenContacts");
    public final List a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private cmug(List list) {
        cqaz.k(!list.isEmpty());
        this.a = list;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01b4 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final cmug b(final int i, String str, final crny crnyVar) throws JSONException, NumberFormatException {
        cmug cmugVar;
        ArrayList arrayList;
        String str2;
        String str3;
        String str4;
        JSONArray jSONArray;
        int i2;
        ArrayList arrayList2;
        JSONArray jSONArray2;
        long j;
        JSONArray jSONArray3;
        String str5 = "range";
        String str6 = "return_number";
        String str7 = "display_name";
        if (TextUtils.isEmpty(str)) {
            ekrw ekrwVarJ = b.j();
            ekrwVarJ.X(eksq.a, "Bugle");
            ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/sms/config/HiddenContacts", "parse", 109, "HiddenContacts.java")).q("HiddenContacts: empty data");
            return null;
        }
        try {
            JSONArray jSONArray4 = new JSONObject(str).getJSONArray("hidden_contact");
            if (jSONArray4 != null) {
                int i3 = 0;
                arrayList = null;
                while (i3 < jSONArray4.length()) {
                    try {
                        JSONObject jSONObject = jSONArray4.getJSONObject(i3);
                        String string = jSONObject.has(str7) ? jSONObject.getString(str7) : null;
                        String string2 = jSONObject.has(str6) ? jSONObject.getString(str6) : null;
                        if (TextUtils.isEmpty(string) && TextUtils.isEmpty(string2)) {
                            ekrw ekrwVarJ2 = b.j();
                            cmugVar = null;
                            try {
                                ekrwVarJ2.X(eksq.a, "Bugle");
                                ((ekrd) ((ekrd) ekrwVarJ2).h("com/google/android/apps/messaging/shared/sms/config/HiddenContacts", "parse", 125, "HiddenContacts.java")).t("HiddenContacts: both display name and return number are empty: %s", jSONObject);
                                str4 = str5;
                                str2 = str6;
                                str3 = str7;
                                jSONArray = jSONArray4;
                                i2 = i3;
                            } catch (JSONException e) {
                                e = e;
                                ekrw ekrwVarJ3 = b.j();
                                ekrwVarJ3.X(eksq.a, "Bugle");
                                ((ekrd) ((ekrd) ((ekrd) ekrwVarJ3).g(e)).h("com/google/android/apps/messaging/shared/sms/config/HiddenContacts", "parse", 175, "HiddenContacts.java")).t("HiddenContacts: failed to parse data\n%s", str);
                                if (arrayList == null) {
                                }
                            }
                        } else {
                            cmugVar = null;
                            str2 = str6;
                            str3 = str7;
                            Optional map = Optional.ofNullable(string2).map(new Function() { // from class: cmud
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    return crnyVar.h(i).h((String) obj);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            });
                            if (!jSONObject.has(str5) || (jSONArray2 = jSONObject.getJSONArray(str5)) == null) {
                                str4 = str5;
                                jSONArray = jSONArray4;
                                i2 = i3;
                                arrayList2 = null;
                            } else {
                                str4 = str5;
                                ArrayList arrayList3 = null;
                                int i4 = 0;
                                while (i4 < jSONArray2.length()) {
                                    JSONObject jSONObject2 = jSONArray2.getJSONObject(i4);
                                    long j2 = -1;
                                    try {
                                        j = Long.parseLong(jSONObject2.getString(ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME));
                                    } catch (Exception unused) {
                                        ekrw ekrwVarJ4 = b.j();
                                        ekrwVarJ4.X(eksq.a, "Bugle");
                                        ((ekrd) ((ekrd) ekrwVarJ4).h("com/google/android/apps/messaging/shared/sms/config/HiddenContacts", "parse", 145, "HiddenContacts.java")).t("HiddenContacts: invalid range: %s", jSONObject2);
                                        j = -1;
                                    }
                                    JSONArray jSONArray5 = jSONArray4;
                                    try {
                                        j2 = Long.parseLong(jSONObject2.getString(ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_END_TIME));
                                        jSONArray3 = jSONArray2;
                                    } catch (Exception unused2) {
                                        ekrw ekrwVarJ5 = b.j();
                                        jSONArray3 = jSONArray2;
                                        ekrwVarJ5.X(eksq.a, "Bugle");
                                        ((ekrd) ((ekrd) ekrwVarJ5).h("com/google/android/apps/messaging/shared/sms/config/HiddenContacts", "parse", 151, "HiddenContacts.java")).t("HiddenContacts: invalid range: %s", jSONObject2);
                                    }
                                    int i5 = i3;
                                    long j3 = j2;
                                    if (j <= 0 || j3 <= 0 || j3 < j) {
                                        ekrw ekrwVarJ6 = b.j();
                                        ekrwVarJ6.X(eksq.a, "Bugle");
                                        ((ekrd) ((ekrd) ekrwVarJ6).h("com/google/android/apps/messaging/shared/sms/config/HiddenContacts", "parse", 160, "HiddenContacts.java")).t("HiddenContacts: invalid range: %s", jSONObject2);
                                    } else {
                                        cmuf cmufVar = new cmuf(j, j3);
                                        if (arrayList3 == null) {
                                            arrayList3 = new ArrayList();
                                        }
                                        ArrayList arrayList4 = arrayList3;
                                        arrayList4.add(cmufVar);
                                        arrayList3 = arrayList4;
                                    }
                                    i4++;
                                    i3 = i5;
                                    jSONArray4 = jSONArray5;
                                    jSONArray2 = jSONArray3;
                                }
                                jSONArray = jSONArray4;
                                i2 = i3;
                                arrayList2 = arrayList3;
                            }
                            if (arrayList2 != null) {
                                cmue cmueVar = new cmue(string, map, arrayList2);
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                arrayList.add(cmueVar);
                            }
                        }
                        i3 = i2 + 1;
                        str6 = str2;
                        str7 = str3;
                        str5 = str4;
                        jSONArray4 = jSONArray;
                    } catch (JSONException e2) {
                        e = e2;
                        cmugVar = null;
                    }
                }
                cmugVar = null;
            } else {
                cmugVar = null;
                arrayList = null;
            }
        } catch (JSONException e3) {
            e = e3;
            cmugVar = null;
            arrayList = null;
        }
        return arrayList == null ? new cmug(arrayList) : cmugVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final cmue a(alqm alqmVar) throws NumberFormatException {
        cczv cczvVar = alvx.a;
        if (alqmVar.x(((Boolean) new alvj().get()).booleanValue())) {
            ekrw ekrwVarJ = b.j();
            ekrwVarJ.X(eksq.a, "Bugle");
            ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/sms/config/HiddenContacts", "find", 198, "HiddenContacts.java")).q("HiddenContacts: invalid input number (empty)");
            return null;
        }
        String strP = alqmVar.p(((Boolean) new alvj().get()).booleanValue());
        if (strP == null) {
            return null;
        }
        int length = strP.length();
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            int iDigit = Character.digit(strP.charAt(i), 10);
            if (iDigit != -1) {
                sb.append(iDigit);
            }
        }
        String string = sb.toString();
        if (TextUtils.isEmpty(string)) {
            ekrw ekrwVarJ2 = b.j();
            ekrwVarJ2.X(eksq.a, "Bugle");
            ((ekrd) ((ekrd) ekrwVarJ2).h("com/google/android/apps/messaging/shared/sms/config/HiddenContacts", "find", 210, "HiddenContacts.java")).t("HiddenContacts: invalid input number: %s", strP);
            return null;
        }
        try {
            long j = Long.parseLong(string);
            loop1: for (cmue cmueVar : this.a) {
                Optional optional = cmueVar.b;
                if (!optional.isEmpty()) {
                    Iterator it = cmueVar.c.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            cmuf cmufVar = (cmuf) it.next();
                            if (j >= cmufVar.a && j <= cmufVar.b) {
                                break loop1;
                            }
                        } else if (alqmVar.equals(optional.get())) {
                        }
                    }
                    return cmueVar;
                }
            }
            return null;
        } catch (NumberFormatException unused) {
            ekrw ekrwVarJ3 = b.j();
            ekrwVarJ3.X(eksq.a, "Bugle");
            ((ekrd) ((ekrd) ekrwVarJ3).h("com/google/android/apps/messaging/shared/sms/config/HiddenContacts", "find", 217, "HiddenContacts.java")).t("HiddenContacts: invalid input number: %s", strP);
            return null;
        }
    }
}
