package com.gotreaux.aoc.utils.matrix.provider;

import com.gotreaux.aoc.utils.enums.EnumUtils;
import com.gotreaux.aoc.utils.enums.LabeledEnum;
import java.lang.reflect.Array;

public class LabeledEnumMatrixProvider<E extends Enum<E> & LabeledEnum<Character>>
        implements MatrixProvider<E> {

    private final Class<E> enumClass;

    public LabeledEnumMatrixProvider(Class<E> enumClass) {
        this.enumClass = enumClass;
    }

    @Override
    public E[][] initialize(int rowCount, int colCount) {
        return (E[][]) Array.newInstance(enumClass, rowCount, colCount);
    }

    @Override
    public E[] mapRow(String rowInput) {
        return rowInput.chars()
                .mapToObj(label -> EnumUtils.of(enumClass, (char) label))
                .toArray(length -> (E[]) Array.newInstance(enumClass, length));
    }
}
