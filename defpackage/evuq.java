package defpackage;

import com.android.vcard.VCardConfig;
import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentMap;
import sun.misc.Unsafe;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class evuq {
    public static final evuq a = new evuq();
    private final ConcurrentMap b = new ConcurrentHashMap();
    private final evty c = new evty();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private evuq() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0454  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final evuz a(Class cls) {
        int i;
        int iCharAt;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int[] iArr;
        int i10;
        int i11;
        char cCharAt;
        int i12;
        char cCharAt2;
        int i13;
        char cCharAt3;
        int i14;
        char cCharAt4;
        int i15;
        char cCharAt5;
        int i16;
        char cCharAt6;
        int i17;
        char cCharAt7;
        int i18;
        char cCharAt8;
        evuz evukVar;
        Object[] objArr;
        int i19;
        int i20;
        int i21;
        evuh evuhVar;
        int[] iArr2;
        int i22;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        String str;
        int i23;
        int i24;
        int i25;
        int i26;
        Field fieldF;
        char cCharAt9;
        int i27;
        int i28;
        int i29;
        int i30;
        Object obj;
        Field fieldF2;
        Object obj2;
        Field fieldF3;
        int i31;
        char cCharAt10;
        int i32;
        int i33;
        char cCharAt11;
        int i34;
        int i35;
        char cCharAt12;
        Object[] objArr2;
        int i36;
        char cCharAt13;
        evth.e(cls, "messageType");
        ConcurrentMap concurrentMap = this.b;
        evuz evuzVar = (evuz) concurrentMap.get(cls);
        if (evuzVar != null) {
            return evuzVar;
        }
        evty evtyVar = this.c;
        evvs evvsVar = evva.a;
        evsn.class.isAssignableFrom(cls);
        evue evueVarA = evtyVar.a.a(cls);
        if (evueVarA.b()) {
            evukVar = new evul(evva.a, evru.a, evueVarA.a());
        } else {
            int i37 = evun.a;
            int i38 = evts.a;
            evvs evvsVar2 = evva.a;
            evrs evrsVar = evueVarA.c() + (-1) != 1 ? evru.a : null;
            boolean z = evueVarA instanceof evus;
            int i39 = evud.a;
            int[] iArr3 = evuk.a;
            if (!z) {
                throw null;
            }
            evus evusVar = (evus) evueVarA;
            String str2 = evusVar.b;
            int length = str2.length();
            int iCharAt2 = 0;
            if (str2.charAt(0) >= 55296) {
                int i40 = 1;
                while (true) {
                    i = i40 + 1;
                    if (str2.charAt(i40) < 55296) {
                        break;
                    }
                    i40 = i;
                }
            } else {
                i = 1;
            }
            int i41 = i + 1;
            int iCharAt3 = str2.charAt(i);
            if (iCharAt3 >= 55296) {
                int i42 = iCharAt3 & 8191;
                int i43 = 13;
                while (true) {
                    i36 = i41 + 1;
                    cCharAt13 = str2.charAt(i41);
                    if (cCharAt13 < 55296) {
                        break;
                    }
                    i42 |= (cCharAt13 & 8191) << i43;
                    i43 += 13;
                    i41 = i36;
                }
                iCharAt3 = i42 | (cCharAt13 << i43);
                i41 = i36;
            }
            if (iCharAt3 == 0) {
                i9 = 0;
                i7 = 0;
                i11 = 0;
                iCharAt = 0;
                i8 = 0;
                iArr = evuk.a;
                i10 = 0;
            } else {
                int i44 = i41 + 1;
                int iCharAt4 = str2.charAt(i41);
                if (iCharAt4 >= 55296) {
                    int i45 = iCharAt4 & 8191;
                    int i46 = 13;
                    while (true) {
                        i18 = i44 + 1;
                        cCharAt8 = str2.charAt(i44);
                        if (cCharAt8 < 55296) {
                            break;
                        }
                        i45 |= (cCharAt8 & 8191) << i46;
                        i46 += 13;
                        i44 = i18;
                    }
                    iCharAt4 = i45 | (cCharAt8 << i46);
                    i44 = i18;
                }
                int i47 = i44 + 1;
                int iCharAt5 = str2.charAt(i44);
                if (iCharAt5 >= 55296) {
                    int i48 = iCharAt5 & 8191;
                    int i49 = 13;
                    while (true) {
                        i17 = i47 + 1;
                        cCharAt7 = str2.charAt(i47);
                        if (cCharAt7 < 55296) {
                            break;
                        }
                        i48 |= (cCharAt7 & 8191) << i49;
                        i49 += 13;
                        i47 = i17;
                    }
                    iCharAt5 = i48 | (cCharAt7 << i49);
                    i47 = i17;
                }
                int i50 = i47 + 1;
                int iCharAt6 = str2.charAt(i47);
                if (iCharAt6 >= 55296) {
                    int i51 = iCharAt6 & 8191;
                    int i52 = 13;
                    while (true) {
                        i16 = i50 + 1;
                        cCharAt6 = str2.charAt(i50);
                        if (cCharAt6 < 55296) {
                            break;
                        }
                        i51 |= (cCharAt6 & 8191) << i52;
                        i52 += 13;
                        i50 = i16;
                    }
                    iCharAt6 = i51 | (cCharAt6 << i52);
                    i50 = i16;
                }
                int i53 = i50 + 1;
                iCharAt = str2.charAt(i50);
                if (iCharAt >= 55296) {
                    int i54 = iCharAt & 8191;
                    int i55 = i53;
                    int i56 = 13;
                    while (true) {
                        i15 = i55 + 1;
                        cCharAt5 = str2.charAt(i55);
                        if (cCharAt5 < 55296) {
                            break;
                        }
                        i54 |= (cCharAt5 & 8191) << i56;
                        i56 += 13;
                        i55 = i15;
                    }
                    iCharAt = i54 | (cCharAt5 << i56);
                    i2 = i15;
                } else {
                    i2 = i53;
                }
                int i57 = i2 + 1;
                iCharAt2 = str2.charAt(i2);
                if (iCharAt2 >= 55296) {
                    int i58 = iCharAt2 & 8191;
                    int i59 = i57;
                    int i60 = 13;
                    while (true) {
                        i14 = i59 + 1;
                        cCharAt4 = str2.charAt(i59);
                        if (cCharAt4 < 55296) {
                            break;
                        }
                        i58 |= (cCharAt4 & 8191) << i60;
                        i60 += 13;
                        i59 = i14;
                    }
                    iCharAt2 = i58 | (cCharAt4 << i60);
                    i3 = i14;
                } else {
                    i3 = i57;
                }
                int i61 = i3 + 1;
                int iCharAt7 = str2.charAt(i3);
                if (iCharAt7 >= 55296) {
                    int i62 = iCharAt7 & 8191;
                    int i63 = i61;
                    int i64 = 13;
                    while (true) {
                        i13 = i63 + 1;
                        cCharAt3 = str2.charAt(i63);
                        if (cCharAt3 < 55296) {
                            break;
                        }
                        i62 |= (cCharAt3 & 8191) << i64;
                        i64 += 13;
                        i63 = i13;
                    }
                    iCharAt7 = i62 | (cCharAt3 << i64);
                    i4 = i13;
                } else {
                    i4 = i61;
                }
                int i65 = i4 + 1;
                int iCharAt8 = str2.charAt(i4);
                if (iCharAt8 >= 55296) {
                    int i66 = iCharAt8 & 8191;
                    int i67 = i65;
                    int i68 = 13;
                    while (true) {
                        i12 = i67 + 1;
                        cCharAt2 = str2.charAt(i67);
                        if (cCharAt2 < 55296) {
                            break;
                        }
                        i66 |= (cCharAt2 & 8191) << i68;
                        i68 += 13;
                        i67 = i12;
                    }
                    iCharAt8 = i66 | (cCharAt2 << i68);
                    i5 = i12;
                } else {
                    i5 = i65;
                }
                int i69 = i5 + 1;
                int iCharAt9 = str2.charAt(i5);
                int i70 = iCharAt8;
                char c = 55296;
                if (iCharAt9 >= 55296) {
                    int i71 = iCharAt9 & 8191;
                    int i72 = 13;
                    while (true) {
                        i6 = i69 + 1;
                        cCharAt = str2.charAt(i69);
                        if (cCharAt < c) {
                            break;
                        }
                        i71 |= (cCharAt & 8191) << i72;
                        i72 += 13;
                        i69 = i6;
                        c = 55296;
                    }
                    iCharAt9 = i71 | (cCharAt << i72);
                } else {
                    i6 = i69;
                }
                i7 = iCharAt4 + iCharAt4 + iCharAt5;
                int[] iArr4 = new int[iCharAt9 + iCharAt7 + i70];
                i8 = iCharAt4;
                i9 = iCharAt7;
                i41 = i6;
                iArr = iArr4;
                i10 = iCharAt6;
                i11 = iCharAt9;
            }
            Object[] objArr3 = evusVar.c;
            int i73 = i41;
            int i74 = i10;
            evuh evuhVar2 = evusVar.a;
            Unsafe unsafe = evuk.b;
            Class<?> cls2 = evuhVar2.getClass();
            int i75 = i9 + i11;
            int i76 = iCharAt2 + iCharAt2;
            int[] iArr5 = new int[iCharAt2 * 3];
            Object[] objArr4 = new Object[i76];
            int i77 = i7;
            int i78 = i73;
            int i79 = i11;
            int i80 = i75;
            int i81 = 0;
            int i82 = 0;
            while (i78 < length) {
                int i83 = i78 + 1;
                int iCharAt10 = str2.charAt(i78);
                int i84 = length;
                if (iCharAt10 >= 55296) {
                    int i85 = iCharAt10 & 8191;
                    int i86 = i83;
                    int i87 = 13;
                    while (true) {
                        i35 = i86 + 1;
                        cCharAt12 = str2.charAt(i86);
                        objArr2 = objArr4;
                        if (cCharAt12 < 55296) {
                            break;
                        }
                        i85 |= (cCharAt12 & 8191) << i87;
                        i87 += 13;
                        i86 = i35;
                        objArr4 = objArr2;
                    }
                    iCharAt10 = i85 | (cCharAt12 << i87);
                    i19 = i35;
                    objArr = objArr2;
                } else {
                    objArr = objArr4;
                    i19 = i83;
                }
                int i88 = i19 + 1;
                int iCharAt11 = str2.charAt(i19);
                if (iCharAt11 >= 55296) {
                    int i89 = iCharAt11 & 8191;
                    int i90 = i88;
                    int i91 = 13;
                    while (true) {
                        i33 = i90 + 1;
                        cCharAt11 = str2.charAt(i90);
                        i34 = i89;
                        if (cCharAt11 < 55296) {
                            break;
                        }
                        i89 = i34 | ((cCharAt11 & 8191) << i91);
                        i91 += 13;
                        i90 = i33;
                    }
                    iCharAt11 = i34 | (cCharAt11 << i91);
                    i20 = i33;
                } else {
                    i20 = i88;
                }
                int[] iArr6 = iArr5;
                if ((iCharAt11 & 1024) != 0) {
                    iArr[i81] = i82;
                    i81++;
                }
                int i92 = iCharAt11 & 255;
                int i93 = i74;
                int i94 = iCharAt11 & 2048;
                if (i92 >= 51) {
                    int i95 = i20 + 1;
                    int iCharAt12 = str2.charAt(i20);
                    if (iCharAt12 >= 55296) {
                        int i96 = iCharAt12 & 8191;
                        int i97 = i95;
                        int i98 = 13;
                        while (true) {
                            i31 = i97 + 1;
                            cCharAt10 = str2.charAt(i97);
                            i32 = i96;
                            if (cCharAt10 < 55296) {
                                break;
                            }
                            i96 = i32 | ((cCharAt10 & 8191) << i98);
                            i98 += 13;
                            i97 = i31;
                        }
                        iCharAt12 = i32 | (cCharAt10 << i98);
                        i28 = i31;
                    } else {
                        i28 = i95;
                    }
                    int i99 = iCharAt12;
                    int i100 = i92 - 51;
                    int i101 = i28;
                    if (i100 == 9 || i100 == 17) {
                        i29 = i77 + 1;
                        int i102 = i82 / 3;
                        objArr[i102 + i102 + 1] = objArr3[i77];
                    } else {
                        if (i100 != 12) {
                            i30 = i94;
                        } else if (evusVar.c() == 1 || i94 != 0) {
                            i29 = i77 + 1;
                            int i103 = i82 / 3;
                            objArr[i103 + i103 + 1] = objArr3[i77];
                        } else {
                            i30 = 0;
                        }
                        int i104 = i99 + i99;
                        obj = objArr3[i104];
                        int i105 = i30;
                        if (obj instanceof Field) {
                            fieldF2 = evuk.f(cls2, (String) obj);
                            objArr3[i104] = fieldF2;
                        } else {
                            fieldF2 = (Field) obj;
                        }
                        i21 = iCharAt10;
                        int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldF2);
                        int i106 = i104 + 1;
                        obj2 = objArr3[i106];
                        if (obj2 instanceof Field) {
                            fieldF3 = evuk.f(cls2, (String) obj2);
                            objArr3[i106] = fieldF3;
                        } else {
                            fieldF3 = (Field) obj2;
                        }
                        int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldF3);
                        str = str2;
                        evuhVar = evuhVar2;
                        iArr2 = iArr;
                        i22 = i105;
                        i78 = i101;
                        i25 = 0;
                        iObjectFieldOffset2 = iObjectFieldOffset4;
                        i26 = iObjectFieldOffset3;
                    }
                    i77 = i29;
                    i30 = i94;
                    int i1042 = i99 + i99;
                    obj = objArr3[i1042];
                    int i1052 = i30;
                    if (obj instanceof Field) {
                    }
                    i21 = iCharAt10;
                    int iObjectFieldOffset32 = (int) unsafe.objectFieldOffset(fieldF2);
                    int i1062 = i1042 + 1;
                    obj2 = objArr3[i1062];
                    if (obj2 instanceof Field) {
                    }
                    int iObjectFieldOffset42 = (int) unsafe.objectFieldOffset(fieldF3);
                    str = str2;
                    evuhVar = evuhVar2;
                    iArr2 = iArr;
                    i22 = i1052;
                    i78 = i101;
                    i25 = 0;
                    iObjectFieldOffset2 = iObjectFieldOffset42;
                    i26 = iObjectFieldOffset32;
                } else {
                    i21 = iCharAt10;
                    int i107 = i77 + 1;
                    Field fieldF4 = evuk.f(cls2, (String) objArr3[i77]);
                    if (i92 == 9 || i92 == 17) {
                        evuhVar = evuhVar2;
                        int i108 = i82 / 3;
                        objArr[i108 + i108 + 1] = fieldF4.getType();
                    } else {
                        if (i92 == 27) {
                            evuhVar = evuhVar2;
                            i27 = 1;
                            i77 += 2;
                        } else if (i92 == 49) {
                            i77 += 2;
                            evuhVar = evuhVar2;
                            i27 = 1;
                        } else {
                            if (i92 == 12 || i92 == 30 || i92 == 44) {
                                evuhVar = evuhVar2;
                                if (evusVar.c() == 1 || i94 != 0) {
                                    i77 += 2;
                                    int i109 = i82 / 3;
                                    objArr[i109 + i109 + 1] = objArr3[i107];
                                    iArr2 = iArr;
                                    i22 = i94;
                                } else {
                                    iArr2 = iArr;
                                    i77 = i107;
                                    i22 = 0;
                                }
                            } else if (i92 == 50) {
                                int i110 = i77 + 2;
                                int i111 = i79 + 1;
                                iArr[i79] = i82;
                                int i112 = i82 / 3;
                                int i113 = i112 + i112;
                                objArr[i113] = objArr3[i107];
                                if (i94 != 0) {
                                    i77 += 3;
                                    objArr[i113 + 1] = objArr3[i110];
                                    iArr2 = iArr;
                                    i22 = i94;
                                    i79 = i111;
                                } else {
                                    i77 = i110;
                                    iArr2 = iArr;
                                    i79 = i111;
                                    i22 = 0;
                                }
                                evuhVar = evuhVar2;
                            } else {
                                evuhVar = evuhVar2;
                            }
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldF4);
                            iObjectFieldOffset2 = 1048575;
                            if ((iCharAt11 & 4096) == 0 || i92 > 17) {
                                str = str2;
                                i23 = i20;
                                i24 = 0;
                            } else {
                                int i114 = i20 + 1;
                                int iCharAt13 = str2.charAt(i20);
                                if (iCharAt13 >= 55296) {
                                    int i115 = iCharAt13 & 8191;
                                    int i116 = 13;
                                    while (true) {
                                        i23 = i114 + 1;
                                        cCharAt9 = str2.charAt(i114);
                                        if (cCharAt9 < 55296) {
                                            break;
                                        }
                                        i115 |= (cCharAt9 & 8191) << i116;
                                        i116 += 13;
                                        i114 = i23;
                                    }
                                    iCharAt13 = i115 | (cCharAt9 << i116);
                                } else {
                                    i23 = i114;
                                }
                                int i117 = i8 + i8 + (iCharAt13 / 32);
                                Object obj3 = objArr3[i117];
                                str = str2;
                                if (obj3 instanceof Field) {
                                    fieldF = (Field) obj3;
                                } else {
                                    fieldF = evuk.f(cls2, (String) obj3);
                                    objArr3[i117] = fieldF;
                                }
                                i24 = iCharAt13 % 32;
                                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldF);
                            }
                            if (i92 >= 18 && i92 <= 49) {
                                iArr2[i80] = iObjectFieldOffset;
                                i80++;
                            }
                            i25 = i24;
                            i26 = iObjectFieldOffset;
                            i78 = i23;
                        }
                        int i118 = i82 / 3;
                        objArr[i118 + i118 + i27] = objArr3[i107];
                        iArr2 = iArr;
                        i22 = i94;
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldF4);
                        iObjectFieldOffset2 = 1048575;
                        if ((iCharAt11 & 4096) == 0) {
                            str = str2;
                            i23 = i20;
                            i24 = 0;
                            if (i92 >= 18) {
                                iArr2[i80] = iObjectFieldOffset;
                                i80++;
                            }
                            i25 = i24;
                            i26 = iObjectFieldOffset;
                            i78 = i23;
                        }
                    }
                    iArr2 = iArr;
                    i22 = i94;
                    i77 = i107;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldF4);
                    iObjectFieldOffset2 = 1048575;
                    if ((iCharAt11 & 4096) == 0) {
                    }
                }
                int i119 = i82 + 1;
                iArr6[i82] = i21;
                int i120 = i82 + 2;
                Unsafe unsafe2 = unsafe;
                iArr6[i119] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 0) | (i22 != 0 ? Integer.MIN_VALUE : 0) | (i92 << 20) | i26;
                i82 += 3;
                iArr6[i120] = (i25 << 20) | iObjectFieldOffset2;
                iArr = iArr2;
                iArr5 = iArr6;
                length = i84;
                i74 = i93;
                objArr4 = objArr;
                evuhVar2 = evuhVar;
                str2 = str;
                unsafe = unsafe2;
            }
            evukVar = new evuk(iArr5, objArr4, i74, iCharAt, evuhVar2, iArr, i11, i75, evvsVar2, evrsVar);
        }
        evth.e(cls, "messageType");
        evuz evuzVar2 = (evuz) concurrentMap.putIfAbsent(cls, evukVar);
        return evuzVar2 != null ? evuzVar2 : evukVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final evuz b(Object obj) {
        return a(obj.getClass());
    }
}
