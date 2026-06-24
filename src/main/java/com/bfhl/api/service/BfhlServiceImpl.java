package com.bfhl.api.service;

import com.bfhl.api.dto.BfhlRequest;
import com.bfhl.api.dto.BfhlResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlService {

    @Value("${bfhl.user.id}")
    private String userId;

    @Value("${bfhl.user.email}")
    private String userEmail;

    @Value("${bfhl.user.roll-number}")
    private String rollNumber;

    @Override
    public BfhlResponse processData(BfhlRequest request) {
        List<String> inputData = request.getData();

        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();
        long totalSum = 0;

        for (String item : inputData) {
            if (isNumber(item)) {
                long number = Long.parseLong(item);
                totalSum += number;

                if (number % 2 == 0) {
                    evenNumbers.add(item);
                } else {
                    oddNumbers.add(item);
                }
            } else if (isAlphabetical(item)) {
                alphabets.add(item.toUpperCase());
            } else {
                specialCharacters.add(item);
            }
        }

        String concatenatedResult = buildAlternatingCapsReversed(inputData);

        BfhlResponse response = new BfhlResponse();
        response.setSuccess(true);
        response.setUserId(userId);
        response.setEmail(userEmail);
        response.setRollNumber(rollNumber);
        response.setOddNumbers(oddNumbers);
        response.setEvenNumbers(evenNumbers);
        response.setAlphabets(alphabets);
        response.setSpecialCharacters(specialCharacters);
        response.setSum(String.valueOf(totalSum));
        response.setConcatString(concatenatedResult);

        return response;
    }

    private boolean isNumber(String value) {
        try {
            Long.parseLong(value);
            return true;
        } catch (NumberFormatException ex) {
            return false;
        }
    }

    private boolean isAlphabetical(String value) {
        for (char ch : value.toCharArray()) {
            if (!Character.isLetter(ch)) {
                return false;
            }
        }
        return !value.isEmpty();
    }

    private String buildAlternatingCapsReversed(List<String> inputData) {
        StringBuilder allLetters = new StringBuilder();

        for (String item : inputData) {
            if (isAlphabetical(item)) {
                allLetters.append(item);
            }
        }

        if (allLetters.isEmpty()) {
            return "";
        }

        String reversed = allLetters.reverse().toString();

        StringBuilder result = new StringBuilder();
        for (int position = 0; position < reversed.length(); position++) {
            char currentChar = reversed.charAt(position);
            if (position % 2 == 0) {
                result.append(Character.toUpperCase(currentChar));
            } else {
                result.append(Character.toLowerCase(currentChar));
            }
        }

        return result.toString();
    }
}
