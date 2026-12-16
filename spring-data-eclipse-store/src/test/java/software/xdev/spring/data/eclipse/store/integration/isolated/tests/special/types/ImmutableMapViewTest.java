/*
 * Copyright © 2024 XDEV Software (https://xdev.software)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package software.xdev.spring.data.eclipse.store.integration.isolated.tests.special.types;

import java.util.Map;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;

import software.xdev.spring.data.eclipse.store.integration.isolated.IsolatedTestAnnotations;


/**
 * #400: Reading {@link Map#values()} of a JDK map caches a synthetic view object in the map. This view must not stop
 * the map from being stored (e.g. hibernate-validator 9.2 reads the values while validating).
 */
@IsolatedTestAnnotations
@ContextConfiguration(classes = {SpecialTypesTestConfiguration.class})
class ImmutableMapViewTest
{
	@Test
	void storeImmutableMapAfterItsValuesViewWasCreated(@Autowired final MapRepository repository)
	{
		final Map<String, String> map = Map.of("1", "1", "2", "2");
		Assertions.assertEquals(2, map.values().size());
		
		repository.save(new MapDaoObject(1, map));
		
		final MapDaoObject stored = repository.findById(1).orElseThrow();
		Assertions.assertEquals(2, stored.getValue().size());
	}
}
