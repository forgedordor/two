package com.sun.jna;

import java.lang.reflect.Field;

/* compiled from: PG */
/* loaded from: classes2.dex */
public class StructureReadContext extends FromNativeContext {
    private Field field;
    private Structure structure;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public StructureReadContext(Structure structure, Field field) {
        super(field.getType());
        this.structure = structure;
        this.field = field;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Field getField() {
        return this.field;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Structure getStructure() {
        return this.structure;
    }
}
