/*
 * Copyright Sadam Altoubasi
 * SPDX-License-Identifier: Apache-2.0
 */

package com.visualpathit.account.service;

/** method for finding already added user !*/
public interface SecurityService {
	/** {@inheritDoc}} !*/
    String findLoggedInUsername();

    void autologin(String username, String password);
}
